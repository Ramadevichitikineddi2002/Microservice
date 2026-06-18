package com.example.order.exception;

import java.time.LocalDateTime;

public class ErrorResponse {
    private String message;
    private int staus;
    private String error;
    private LocalDateTime timestamp;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStaus() {
        return staus;
    }

    public void setStaus(int staus) {
        this.staus = staus;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public ErrorResponse() {

    }

    public ErrorResponse(String message, int staus, String error, LocalDateTime timestamp) {
        this.message = message;
        this.staus = staus;
        this.error = error;
        this.timestamp = timestamp;
    }
}
