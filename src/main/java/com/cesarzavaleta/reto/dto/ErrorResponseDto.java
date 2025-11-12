package com.cesarzavaleta.reto.dto;

import lombok.Data;

import java.time.Instant;

/**
 * The type Error response dto.
 */
@Data
public class ErrorResponseDto {
    /**
     * The Timestamp.
     */
    private Instant timestamp;
    /**
     * The Status.
     */
    private int status;
    /**
     * The Error.
     */
    private String error;
    /**
     * The Message.
     */
    private String message;

    /**
     * Instantiates a new Error response dto.
     *
     * @param status  the status
     * @param error   the error
     * @param message the message
     */
    public ErrorResponseDto(int status, String error, String message) {
        this.timestamp = Instant.now();
        this.status = status;
        this.error = error;
        this.message = message;
    }
}
