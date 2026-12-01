package com.academy.lab.backend;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** The one place that talks to the Academy dev API. Everything else in this app calls this class. */
@Component
public class AcademyDevApi {
    private final RestClient http;
    private final ObjectMapper mapper;
    private final String baseUrl;

    public AcademyDevApi(@Value("${academy.dev-api.base-url}") String baseUrl, ObjectMapper mapper) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5_000);
        factory.setReadTimeout(20_000);
        this.baseUrl = baseUrl;
        this.mapper = mapper;
        this.http = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .defaultHeader("Accept", "application/json")
                .build();
    }

    /**
     * GET {baseUrl}{path} and return the JSON as-is (no DTO copies of the Academy classes needed).
     * The body is read as text first, so a login page or web-app page (HTML) gives a clear message
     * instead of a confusing "no suitable HttpMessageConverter" error.
     */
    public JsonNode get(String path, Object... uriVariables) {
        String body = http.get().uri(path, uriVariables).retrieve().body(String.class);
        String trimmed = body == null ? "" : body.trim();
        if (!trimmed.startsWith("{") && !trimmed.startsWith("[")) {
            String peek = trimmed.length() > 80 ? trimmed.substring(0, 80) : trimmed;
            throw new IllegalStateException("Expected JSON from " + baseUrl + path + " but got something else (a web page or login page?). Starts with: " + peek);
        }
        try {
            return mapper.readTree(trimmed);
        } catch (Exception e) {
            throw new IllegalStateException("Invalid JSON from " + baseUrl + path + ": " + e.getMessage());
        }
    }
}
