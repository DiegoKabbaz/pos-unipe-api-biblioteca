package com.pos.biblioteca.api_biblioteca.exception;

import java.time.LocalDateTime;

public class ApiError {

    private LocalDateTime timestamp;
    private Integer status;
    private String message;

    public ApiError(Integer status, String message) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
    }

    // Getters
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}