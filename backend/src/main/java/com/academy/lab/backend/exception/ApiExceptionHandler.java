package com.academy.lab.backend;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.UnknownContentTypeException;
import org.springframework.web.client.RestClientResponseException;

/** Turns dev-API failures into clear JSON errors the UI can show. */
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<Map<String, Object>> upstream(RestClientResponseException e) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(Map.of(
                "error", "The Academy dev API answered " + e.getStatusCode().value(),
                "upstreamStatus", e.getStatusCode().value()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> badUpstreamBody(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(Map.of("error", String.valueOf(e.getMessage())));
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<Map<String, Object>> unreachable(ResourceAccessException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                "error", "Cannot reach the Academy dev API (VPN or network?): " + e.getMessage()));
    }

    /** The dev API answered, but not with JSON (usually an HTML page: wrong host or a login redirect). */
    @ExceptionHandler(UnknownContentTypeException.class)
    public ResponseEntity<Map<String, Object>> notJson(UnknownContentTypeException e) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(Map.of(
                "error", "The Academy dev API returned " + e.getContentType() + " instead of JSON. "
                        + "Check academy.dev-api.base-url (it must be the services host, e.g. https://dev-academyservices.wavemaker.ai/wacservices)."));
    }
}
