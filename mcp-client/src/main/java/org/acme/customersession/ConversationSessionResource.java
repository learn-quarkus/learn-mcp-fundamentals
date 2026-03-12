package org.acme.customersession;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/customer-sessions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ConversationSessionResource {

    @Inject
    ConversationSessionService sessionService;

    @POST
    @Path("/save")
    public Response createSession(ConversationSessionRequest request) {
        if (request.sessionId == null || request.sessionId.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("sessionId is required")
                    .build();
        }
        if (request.userId == null || request.userId.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("userId is required")
                    .build();
        }

        ConversationSession session = sessionService.createSession(
                request.sessionId,
                request.userId,
                request.conversationDetails
        );

        return Response.status(Response.Status.CREATED).entity(session).build();
    }

    @GET
    @Path("/{sessionId}")
    public Response getSession(@PathParam("sessionId") String sessionId) {
        return sessionService.findBySessionId(sessionId)
                .map(session -> Response.ok(session).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    @Path("/user/{userId}")
    public List<ConversationSession> getSessionsByUserId(@PathParam("userId") String userId) {
        return sessionService.findByUserId(userId);
    }

    @GET
    public List<ConversationSession> getAllSessions() {
        return sessionService.findAll();
    }

    @PUT
    @Path("/{sessionId}")
    public Response updateSession(@PathParam("sessionId") String sessionId,
                                   ConversationSessionRequest request) {
        ConversationSession session = sessionService.updateSession(sessionId, request.conversationDetails);
        if (session == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(session).build();
    }

    @DELETE
    @Path("/{sessionId}")
    public Response deleteSession(@PathParam("sessionId") String sessionId) {
        boolean deleted = sessionService.deleteSession(sessionId);
        if (deleted) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    public static class ConversationSessionRequest {
        public String sessionId;
        public String userId;
        public String conversationDetails;
    }
}
