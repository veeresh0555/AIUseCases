package com.walk.exception;

public record ErrorResponse(
        String message,
        int status,
        long timestamp
) {}