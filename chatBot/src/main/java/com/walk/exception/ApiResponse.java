package com.walk.exception;

public record ApiResponse<T>(
        boolean success,
        T data,
        ErrorResponse error,
        long timestamp
) {}
