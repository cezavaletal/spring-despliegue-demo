package com.cesarzavaleta.reto.error;


import com.cesarzavaleta.reto.dto.ErrorResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

/**
 * The type Global exception handler.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handle response status exception mono.
     *
     * @param ex the ex
     * @return the mono
     */
    @ExceptionHandler(ResponseStatusException.class)
    public Mono<ResponseEntity<ErrorResponseDto>> handleResponseStatusException(ResponseStatusException ex) {
        ErrorResponseDto errorBody = new ErrorResponseDto(
                ex.getStatusCode().value(),
                ex.getStatusCode().toString(),
                ex.getReason()
        );

        return Mono.just(ResponseEntity.status(ex.getStatusCode()).body(errorBody));
    }

}