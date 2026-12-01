package com.academy.lab.mcp.client;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/** Calls the catalog-backend REST API. Each MCP tool is a thin wrapper around one of these calls. */
@Component
public class BackendClient {
    private final RestClient http;

    public BackendClient(@Value("${catalog.backend.url}") String baseUrl) {
        this.http = RestClient.builder().baseUrl(baseUrl).build();
    }

    public JsonNode certifications() {
        return http.get().uri("/certifications").retrieve().body(JsonNode.class);
    }

    public JsonNode certification(long id) {
        return http.get().uri("/certifications/{id}", id).retrieve().body(JsonNode.class);
    }

    public JsonNode modules(long certificationId) {
        return http.get().uri("/certifications/{id}/modules", certificationId).retrieve().body(JsonNode.class);
    }
}
