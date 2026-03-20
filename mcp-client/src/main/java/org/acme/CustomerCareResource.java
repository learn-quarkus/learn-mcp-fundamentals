package org.acme;


import java.util.logging.Logger;

import org.acme.customersession.ConversationSessionService;
import org.acme.guardrails.PromptInjectionValidator;
import org.acme.guardrails.PromptInjectionValidator.ValidationResult;
import org.eclipse.microprofile.jwt.JsonWebToken;

import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;

@Path("/support")
public class CustomerCareResource {

    @Inject
    private CustomerSupportAgent customerSupportAgent;

    @Inject
    private ConversationSessionService conversationSessionService;

    @Inject
    JsonWebToken jwt;

    @Inject
    PromptInjectionValidator promptInjectionValidator;


    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/chat")
    @Produces(MediaType.TEXT_PLAIN)
    @Authenticated
    public String chat(@QueryParam("message") String message, @QueryParam("sessionId") String sessionId,  @Context HttpHeaders headers) {
        Logger logger = Logger.getLogger(CustomerCareResource.class.getName());

        
        logger.info("Received chat message: " + message + " for sessionId: " + sessionId);
        

        // Print all headers
        logger.info("=== Headers ===");
        headers.getRequestHeaders().forEach((key, value) -> {
            logger.info(key + ": " + value);
        });
        // Extract userId from JWT token
        String username = jwt.getClaim("preferred_username"); // for username
        logger.info("===============User name from JWT token: " + username);

        logger.info("===============");

        if (message == null || message.isBlank()) {
            return "Please provide a message.";
        }

        // // Validate input for prompt injection attempts
        // ValidationResult validationResult = promptInjectionValidator.validate(message);
        // if (!validationResult.isValid()) {
        //     logger.warning("Prompt injection attempt detected for user: " + username + " - Message: " + message);
        //     return buildJsonResponse("I'm sorry, but I cannot process that request. " + validationResult.getErrorMessage());
        // }

        String returnMessage = customerSupportAgent.chat(sessionId, message, username);

        //conversationSessionService.createSession(sessionId, userId, returnMessage);

        return returnMessage;

    }


    @GET
    @Path("/chat/end")
    @Produces(MediaType.TEXT_PLAIN)
    public String endChat( @QueryParam("sessionId") String sessionId) {
        Logger.getLogger(CustomerCareResource.class.getName()).info("Ending chat for sessionId: " + sessionId);
        customerSupportAgent.chat(sessionId, "User has ended the chat session.", "System");
        // Implementation for ending the chat session
        return "Chat session ended for sessionId: " + sessionId;
    }

    /**
     * Builds a JSON response matching the expected format
     */
    private String buildJsonResponse(String message) {
        return String.format("{\"response\": \"%s\"}", message.replace("\"", "\\\""));
    }
}