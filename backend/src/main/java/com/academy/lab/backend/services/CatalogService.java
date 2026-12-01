package com.academy.lab.backend;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.HashSet;
import java.util.Set;
import org.springframework.stereotype.Service;

/**
 * Certifications, modules and chapters, read from the Academy dev API.
 * Uses only endpoints that the Academy security config leaves public:
 *   GET /certifications/certifiable, GET /certifications/free, GET /certifications/{id}/details
 */
@Service
public class CatalogService {
    private final AcademyDevApi api;
    private final ObjectMapper mapper;

    public CatalogService(AcademyDevApi api, ObjectMapper mapper) {
        this.api = api;
        this.mapper = mapper;
    }

    /** Certifiable (paid / exam) and free certifications in one list; each item gets an "access" field. */
    public ArrayNode certifications() {
        ArrayNode out = mapper.createArrayNode();
        Set<Long> seen = new HashSet<>();
        add(out, seen, api.get("/certifications/certifiable"), "certifiable");
        add(out, seen, api.get("/certifications/free"), "free");
        return out;
    }

    /** One certification with its modules (and the chapters inside each module). */
    public JsonNode certification(long id) {
        return api.get("/certifications/{id}/details", id);
    }

    public JsonNode modules(long certificationId) {
        return certification(certificationId).path("modules");
    }

    private void add(ArrayNode out, Set<Long> seen, JsonNode items, String access) {
        if (items == null || !items.isArray()) return;
        for (JsonNode item : items) {
            if (!seen.add(item.path("id").asLong())) continue;
            ObjectNode copy = item.deepCopy();
            copy.put("access", access);
            out.add(copy);
        }
    }
}
