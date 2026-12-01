# Academy Catalog lab (fresh start)

Three small apps. No database, no AI yet.

    ui (React :5173) --/api--> backend (Spring Boot :8080) --HTTPS--> Academy DEV API (dev-academyservices.wavemaker.ai)
                                   ^
    ui (MCP tab) --/mcp--> mcp-server (Spring Boot :8001) --HTTP--> backend

- backend: certifications, modules and chapters from the Academy dev API (public endpoints only, no login).
- mcp-server: three tools (list_certifications, get_certification, list_modules) that call the backend.
- ui: Catalog tab (browse) and MCP tools tab (do the MCP handshake and call tools by hand).
- data/transcripts: copy of the Academy transcript markdown files, for the later chunking / embedding / RAG steps.

## Run (3 terminals, from this folder)

    cd backend    && ./mvnw spring-boot:run
    cd mcp-server && ./mvnw spring-boot:run
    cd ui         && npm install && npm run dev        # http://localhost:5173

Needs Java 17 and network access to https://dev-academyservices.wavemaker.ai (VPN if your office requires it).
Another dev URL: `ACADEMY_DEV_API=https://.../wacservices ./mvnw spring-boot:run` in backend.

## Quick checks

    curl localhost:8080/api/health
    curl localhost:8080/api/certifications
    curl -s localhost:8001/mcp -H 'Content-Type: application/json' -d '{"jsonrpc":"2.0","id":1,"method":"tools/list"}'

Later: agent, chunking, embeddings, reranking (RAG), LiteLLM, Langfuse, LangGraph, LangChain, harness, observability.
`lab.env` (your cloud keys) is kept for those steps and is git-ignored; none of it is needed yet.
