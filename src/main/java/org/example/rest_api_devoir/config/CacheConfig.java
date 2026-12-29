
package org.example.rest_api_devoir.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.ShallowEtagHeaderFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;


@Configuration
public class CacheConfig {

    @Bean
    public FilterRegistrationBean<ShallowEtagHeaderFilter>
    shallowEtagHeaderFilter() {

        FilterRegistrationBean<ShallowEtagHeaderFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new ShallowEtagHeaderFilter());
        registration.addUrlPatterns("/api/*");
        registration.setName("etagFilter");
        registration.setOrder(1);

        return registration;
    }

    @Bean
    public FilterRegistrationBean<CacheControlFilter>
    cacheControlFilter() {

        FilterRegistrationBean<CacheControlFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new CacheControlFilter());
        registration.addUrlPatterns("/api/*");
        registration.setName("cacheControlFilter");
        registration.setOrder(2);

        return registration;
    }

    @Bean
    public FilterRegistrationBean<CompressionFilter> compressionFilter() {
        FilterRegistrationBean<CompressionFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new CompressionFilter());
        registration.addUrlPatterns("/api/*");
        registration.setOrder(3);

        return registration;
    }
}
