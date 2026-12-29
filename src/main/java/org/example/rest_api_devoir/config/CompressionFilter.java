
package org.example.rest_api_devoir.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPOutputStream;


public class CompressionFilter implements Filter {

    private static final int MIN_SIZE = 256;

    @Override
    public void doFilter(
            jakarta.servlet.ServletRequest request,
            jakarta.servlet.ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Ne pas intercepter les réponses asynchrones.
        if (httpRequest.isAsyncStarted()
                || httpRequest.getDispatcherType()
                == jakarta.servlet.DispatcherType.ASYNC) {
            chain.doFilter(request, response);
            return;
        }

        BufferedResponseWrapper wrapped =
                new BufferedResponseWrapper(httpResponse);

        chain.doFilter(request, wrapped);

        wrapped.finish();

        byte[] body = wrapped.getBody();

        int status = wrapped.getStatus();
        String contentType = wrapped.getContentType();

        boolean eligible =
                !httpRequest.getMethod().equalsIgnoreCase("HEAD")
                        && status != 204
                        && status != 304
                        && status >= 200
                        && !wrapped.containsHeader("Content-Encoding")
                        && !wrapped.containsHeader("Content-Range")
                        && contentType != null
                        && isCompressible(contentType)
                        && body.length >= MIN_SIZE;

        if (!eligible) {
            writeOriginal(httpResponse, body);
            return;
        }

        addVaryHeader(httpResponse);

        String encoding = chooseEncoding(
                httpRequest.getHeader("Accept-Encoding")
        );

        if (encoding == null) {
            writeOriginal(httpResponse, body);
            return;
        }

        byte[] compressedBody = compress(body, encoding);

        httpResponse.setHeader("Content-Encoding", encoding);
        httpResponse.setHeader("Content-Length",
                String.valueOf(compressedBody.length));

        httpResponse.getOutputStream().write(compressedBody);
    }

    private boolean isCompressible(String contentType) {
        String type = contentType.toLowerCase(Locale.ROOT);

        return type.startsWith("text/")
                || type.contains("application/json")
                || type.contains("application/xml")
                || type.contains("+json")
                || type.contains("+xml");
    }

    private String chooseEncoding(String acceptEncoding) {
        if (acceptEncoding == null || acceptEncoding.isBlank()) {
            return null;
        }

        double gzipQ = qualityFor(acceptEncoding, "gzip");
        double deflateQ = qualityFor(acceptEncoding, "deflate");

        if (gzipQ <= 0 && deflateQ <= 0) {
            return null;
        }

        // GZIP est privilégié en cas d'égalité.
        return gzipQ >= deflateQ ? "gzip" : "deflate";
    }

    private double qualityFor(String header, String wantedEncoding) {
        Double explicitQuality = null;
        Double wildcardQuality = null;

        for (String part : header.split(",")) {
            String[] pieces = part.trim().split(";");

            String coding = pieces[0].trim().toLowerCase(Locale.ROOT);
            double quality = 1.0;

            for (int i = 1; i < pieces.length; i++) {
                String parameter = pieces[i].trim();

                if (parameter.startsWith("q=")) {
                    try {
                        quality = Double.parseDouble(
                                parameter.substring(2).trim()
                        );
                        quality = Math.max(0.0, Math.min(1.0, quality));
                    } catch (NumberFormatException exception) {
                        quality = 0.0;
                    }
                }
            }

            if (coding.equals(wantedEncoding)) {
                explicitQuality = quality;
            } else if (coding.equals("*")) {
                wildcardQuality = quality;
            }
        }

        if (explicitQuality != null) {
            return explicitQuality;
        }

        return wildcardQuality != null ? wildcardQuality : 0.0;
    }

    private byte[] compress(byte[] body, String encoding)
            throws IOException {

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (OutputStream compressor =
                     encoding.equals("gzip")
                             ? new GZIPOutputStream(output)
                             : new DeflaterOutputStream(output)) {
            compressor.write(body);
        }

        return output.toByteArray();
    }

    private void addVaryHeader(HttpServletResponse response) {
        String existing = response.getHeader("Vary");

        if (existing == null || existing.isBlank()) {
            response.setHeader("Vary", "Accept-Encoding");
        } else if (!existing.equals("*")
                && !existing.toLowerCase(Locale.ROOT)
                .contains("accept-encoding")) {
            response.setHeader("Vary", existing + ", Accept-Encoding");
        }
    }

    private void writeOriginal(HttpServletResponse response, byte[] body)
            throws IOException {

        response.setContentLength(body.length);
        response.getOutputStream().write(body);
    }

    private static class BufferedResponseWrapper
            extends HttpServletResponseWrapper {

        private final ByteArrayOutputStream buffer =
                new ByteArrayOutputStream();

        private ServletOutputStream outputStream;
        private PrintWriter writer;
        private boolean streamUsed;
        private boolean writerUsed;

        BufferedResponseWrapper(HttpServletResponse response) {
            super(response);
        }

        @Override
        public ServletOutputStream getOutputStream() {
            if (writerUsed) {
                throw new IllegalStateException(
                        "getWriter() a déjà été appelé."
                );
            }

            streamUsed = true;

            if (outputStream == null) {
                outputStream = new ServletOutputStream() {
                    @Override
                    public void write(int value) {
                        buffer.write(value);
                    }

                    @Override
                    public void write(byte[] bytes, int offset, int length) {
                        buffer.write(bytes, offset, length);
                    }

                    @Override
                    public boolean isReady() {
                        return true;
                    }

                    @Override
                    public void setWriteListener(WriteListener listener) {
                        // Le filtre utilise un buffer synchrone.
                    }
                };
            }

            return outputStream;
        }

        @Override
        public PrintWriter getWriter() throws IOException {
            if (streamUsed) {
                throw new IllegalStateException(
                        "getOutputStream() a déjà été appelé."
                );
            }

            writerUsed = true;

            if (writer == null) {
                String encoding = getCharacterEncoding();

                if (encoding == null) {
                    encoding = "ISO-8859-1";
                }

                writer = new PrintWriter(
                        new OutputStreamWriter(
                                buffer,
                                Charset.forName(encoding)
                        )
                );
            }

            return writer;
        }

        @Override
        public void flushBuffer() throws IOException {
            if (writer != null) {
                writer.flush();
            }

            if (outputStream != null) {
                outputStream.flush();
            }
        }

        @Override
        public void resetBuffer() {
            buffer.reset();
        }

        void finish() throws IOException {
            flushBuffer();
        }

        byte[] getBody() {
            return buffer.toByteArray();
        }
    }
}
