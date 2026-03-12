package org.acme;


import java.util.logging.Logger;

import org.acme.customersession.ConversationSessionService;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/support")
public class CustomerCareResource {

    @Inject
    private CustomerSupportAgent customerSupportAgent;

    @Inject
    private ConversationSessionService conversationSessionService;

    
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/chat")
    @Produces(MediaType.TEXT_PLAIN)
    public String chat(@QueryParam("message") String message, @QueryParam("sessionId") String sessionId, @QueryParam("userId") String userId) { 
        Logger.getLogger(CustomerCareResource.class.getName()).info("Received chat message: " + message + " for sessionId: " + sessionId + " and userId: " + userId);
        if (message == null || message.isBlank()) {
            return "Please provide a message.";
        }
        String returnMessage = customerSupportAgent.chat(sessionId, message);

        //conversationSessionService.createSession(sessionId, userId, returnMessage);

        return returnMessage;

    }


    @GET
    @Path("/chat/end")
    @Produces(MediaType.TEXT_PLAIN)
    public String endChat( @QueryParam("sessionId") String sessionId) { 
        Logger.getLogger(CustomerCareResource.class.getName()).info("Ending chat for sessionId: " + sessionId);
        customerSupportAgent.chat(sessionId, "User has ended the chat session.");
        // Implementation for ending the chat session
        return "Chat session ended for sessionId: " + sessionId;
    }
}