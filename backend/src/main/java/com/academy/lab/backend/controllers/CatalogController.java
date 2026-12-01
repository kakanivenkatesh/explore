package com.academy.lab.backend;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** The REST API used by the UI and by the MCP server. */
@RestController
@RequestMapping("/api")
public class CatalogController {
    private final CatalogService catalog;

    public CatalogController(CatalogService catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "app", "catalog-backend");
    }

    @GetMapping("/certifications")
    public JsonNode certifications() {
        return catalog.certifications();
    }

    @GetMapping("/certifications/{id}")
    public JsonNode certification(@PathVariable long id) {
        return catalog.certification(id);
    }

    @GetMapping("/certifications/{id}/modules")
    public JsonNode modules(@PathVariable long id) {
        return catalog.modules(id);
    }
}
