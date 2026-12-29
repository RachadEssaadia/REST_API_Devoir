package org.example.rest_api_devoir.exception;

public class ResourceNotFoundException extends RuntimeException {

    private final String messageKey;
    private final String resourceId;

    public ResourceNotFoundException(String messageKey, String resourceId) {
        super(messageKey);
        this.messageKey = messageKey;
        this.resourceId = resourceId;
    }

    public String getMessageKey() {
        return messageKey;
    }

    public String getResourceId() {
        return resourceId;
    }
}