package org.acme.headers;

import java.util.logging.Logger;

import io.quarkiverse.langchain4j.mcp.auth.McpClientAuthProvider;
import io.quarkiverse.langchain4j.mcp.runtime.McpClientName;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

@McpClientName("atlassian")
public class MyMcpAuthProvider implements McpClientAuthProvider {

    Logger logger = Logger.getLogger(MyMcpAuthProvider.class.getName());

    @Override
    public String getAuthorization(Input input) {
        logger.info("~~~~getAuthorization called");
        logger.info("Input message: " + input.uri());
        String token = retrieveToken(input);
        return "Bearer " + token;
    }

    private String retrieveToken(Input input) {
        // Logic to extract token from DB, session, etc.
        return "amF5YWNocmlzdGluYSthdGxhc3NpYW5AZ21haWwuY29tOkFUQVRUM3hGZkdGMEZsMUktaEh0aElLSm9TNndmWjNFZ0dVWFF4T0RYN3l3eC1RWFR3OWdldF9IcDRwZEFXaEQyZ0xaQ3pjQ0JINk5BemRPQzROeFlGYmw5emU5MVdGcUtfdXhyNDVHcXFlR1ZUbWZpSDM1TmJSa0thTW1pckZOTkRNOVB3LW80elFzRTUwZDYxeDZiSGtGaHRrdEtDZldCYkN0MklrRF9xdm1wMnBzMnRQNW1IOD1DNjkwQ0JFQg==";
    }
}