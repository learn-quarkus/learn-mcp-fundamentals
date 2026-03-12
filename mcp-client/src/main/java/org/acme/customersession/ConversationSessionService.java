package org.acme.customersession;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ConversationSessionService {

    @Transactional
    public ConversationSession createSession(String sessionId, String userId, String conversationDetails) {
        ConversationSession session = new ConversationSession();
        session.sessionId = sessionId;
        session.userId = userId;
        session.conversationDetails = conversationDetails;
        session.persist();
        return session;
    }

    @Transactional
    public ConversationSession updateSession(String sessionId, String conversationDetails) {
        ConversationSession session = ConversationSession.find("sessionId", sessionId).firstResult();
        if (session != null) {
            session.conversationDetails = conversationDetails;
            session.persist();
        }
        return session;
    }

    public Optional<ConversationSession> findBySessionId(String sessionId) {
        return ConversationSession.find("sessionId", sessionId).firstResultOptional();
    }

    public List<ConversationSession> findByUserId(String userId) {
        return ConversationSession.list("userId", userId);
    }

    public List<ConversationSession> findAll() {
        return ConversationSession.listAll();
    }

    @Transactional
    public boolean deleteSession(String sessionId) {
        return ConversationSession.delete("sessionId", sessionId) > 0;
    }
}
