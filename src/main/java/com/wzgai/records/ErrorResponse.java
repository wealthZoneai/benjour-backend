package com.wzgai.records;

public record ErrorResponse(
        String timestamp,
        int status,
        String error,
        String message
) {
}