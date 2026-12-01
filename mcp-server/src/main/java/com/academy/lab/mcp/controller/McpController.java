package com.academy.lab.mcp.controller;

import com.academy.lab.mcp.tools.ToolCatalog;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * The Model Context Protocol, written by hand. MCP = JSON-RPC 2.0 messages POSTed to one URL (/mcp):
 *   initialize                 handshake: protocol version, capabilities, server name
 *   notifications/initialized  "ready" (a notification: no id, HTTP 202, no body)
 *   tools/list                 what tools exist (names, descriptions, JSON schemas)
 *   tools/call                 run one tool; the result is content[] of text plus isError
 */
@RestController
public class McpController {
    private static final Logger log = LoggerFactory.getLogger(McpController.class);

    private final ToolCatalog catalog;
    private final ObjectMapper mapper;

    public McpController(ToolCatalog catalog, ObjectMapper mapper) {
        this.catalog = catalog;
        this.mapper = mapper;
    }

    @GetMapping("/health")
    public java.util.Map<String, String> health() {
        return java.util.Map.of("status", "ok", "app", "catalog-mcp-server");
    }

    @PostMapping(value = "/mcp", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> handle(@RequestBody String body) {
        JsonNode req;
        try {
            req = mapper.readTree(body);
        } catch (Exception e) {
            return json(error(null, -32700, "Parse error"));
        }
        String method = req.path("method").asText("");
        JsonNode id = req.get("id");
        if (id == null || id.isNull()) {                       // a notification: no answer
            log.debug("notification {}", method);
            return ResponseEntity.accepted().build();
        }
        log.info("rpc {}", method);
        return switch (method) {
            case "initialize" -> json(result(id, initialize(req.path("params"))));
            case "ping" -> json(result(id, mapper.createObjectNode()));
            case "tools/list" -> {
                ObjectNode r = mapper.createObjectNode();
                r.set("tools", catalog.list());
                yield json(result(id, r));
            }
            case "tools/call" -> json(result(id, callTool(req.path("params"))));
            default -> json(error(id, -32601, "Method not found: " + method));
        };
    }

    private ObjectNode initialize(JsonNode params) {
        ObjectNode r = mapper.createObjectNode();
        r.put("protocolVersion", params.path("protocolVersion").asText("2025-03-26"));
        r.putObject("capabilities").putObject("tools").put("listChanged", false);
        r.putObject("serverInfo").put("name", "catalog-mcp-server").put("version", "1.0.0");
        return r;
    }

    private ObjectNode callTool(JsonNode params) {
        String name = params.path("name").asText();
        ObjectNode r = mapper.createObjectNode();
        ArrayNode content = r.putArray("content");
        try {
            Object out = catalog.call(name, params.path("arguments"));
            content.addObject().put("type", "text").put("text", mapper.writerWithDefaultPrettyPrinter().writeValueAsString(out));
            r.put("isError", false);
            log.info("tool {} ok", name);
        } catch (Exception e) {
            // A failing tool is reported INSIDE a normal result so the model can read it and recover.
            log.warn("tool {} failed: {}", name, e.getMessage());
            content.addObject().put("type", "text").put("text", "{\"error\":" + mapper.valueToTree(String.valueOf(e.getMessage())) + "}");
            r.put("isError", true);
        }
        return r;
    }

    private ObjectNode result(JsonNode id, JsonNode result) {
        ObjectNode n = mapper.createObjectNode();
        n.put("jsonrpc", "2.0");
        n.set("id", id);
        n.set("result", result);
        return n;
    }

    private ObjectNode error(JsonNode id, int code, String message) {
        ObjectNode n = mapper.createObjectNode();
        n.put("jsonrpc", "2.0");
        if (id == null) n.putNull("id"); else n.set("id", id);
        n.putObject("error").put("code", code).put("message", message);
        return n;
    }

    private ResponseEntity<String> json(ObjectNode n) {
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(n.toString());
    }
}
