package com.tutorialt.exception;

import java.time.LocalDateTime;

/**
 * Standard error response DTO
 */
public record ErrorResponse(
    int status,
    String message,
    LocalDateTime timestamp
) {}
