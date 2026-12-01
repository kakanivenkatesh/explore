package com.academy.lab.mcp.tools;

import com.academy.lab.mcp.client.BackendClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import org.springframework.stereotype.Component;

/**
 * The tools this MCP server offers. A tool = name + description (what the model reads to decide)
 * + JSON schema for its arguments + the Java code that runs when it is called.
 */
@Component
public class ToolCatalog {
    private record Tool(String name, String description, String schema, Function<JsonNode, Object> run) {}

    private final Map<String, Tool> tools = new LinkedHashMap<>();
    private final ObjectMapper mapper;

    public ToolCatalog(BackendClient backend, ObjectMapper mapper) {
        this.mapper = mapper;

        add("list_certifications",
                "List all Academy certifications (title, category, module count, duration, free or certifiable). READ-ONLY.",
                """
                {"type":"object","properties":{}}""",
                args -> backend.certifications());

        add("get_certification",
                "Get one certification with its modules and the chapters inside each module. READ-ONLY.",
                """
                {"type":"object","properties":{
                  "certificationId":{"type":"integer","description":"Certification id from list_certifications"}},
                 "required":["certificationId"]}""",
                args -> backend.certification(needLong(args, "certificationId")));

        add("list_modules",
                "List the modules of one certification. READ-ONLY.",
                """
                {"type":"object","properties":{
                  "certificationId":{"type":"integer","description":"Certification id from list_certifications"}},
                 "required":["certificationId"]}""",
                args -> backend.modules(needLong(args, "certificationId")));
    }

    private void add(String name, String description, String schema, Function<JsonNode, Object> run) {
        tools.put(name, new Tool(name, description, schema, run));
    }

    private static long needLong(JsonNode args, String field) {
        if (!args.path(field).canConvertToLong()) throw new IllegalArgumentException(field + " (integer) is required");
        return args.path(field).asLong();
    }

    /** The answer to MCP's tools/list. */
    public ArrayNode list() {
        ArrayNode out = mapper.createArrayNode();
        for (Tool t : tools.values()) {
            ObjectNode o = out.addObject();
            o.put("name", t.name());
            o.put("description", t.description());
            try {
                o.set("inputSchema", mapper.readTree(t.schema()));
            } catch (Exception e) {
                throw new IllegalStateException("Bad schema for " + t.name(), e);
            }
        }
        return out;
    }

    /** The work behind tools/call. */
    public Object call(String name, JsonNode args) {
        Tool t = tools.get(name);
        if (t == null) throw new IllegalArgumentException("Unknown tool " + name);
        return t.run().apply(args);
    }
}
