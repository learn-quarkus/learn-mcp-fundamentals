package org.acme.headers;

import dev.langchain4j.mcp.client.McpCallContext;
import dev.langchain4j.mcp.client.McpHeadersSupplier;
import io.quarkiverse.langchain4j.mcp.runtime.McpClientName;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Map;
import java.util.logging.Logger;

@McpClientName("atlassian")
@ApplicationScoped
public class MyHeaderProvider implements McpHeadersSupplier {
    
    Logger logger = Logger.getLogger(MyHeaderProvider.class.getName());
    @Override
    public Map<String,String> apply(McpCallContext context) {
        // return a map with headers here
        logger.info("~~~~HeadersSupplier called for client: " + context.message());
        return Map.of(
            "X-Custom-Header", "CustomValue",
            "X-Request-ID", "value 2"
        );
    }}