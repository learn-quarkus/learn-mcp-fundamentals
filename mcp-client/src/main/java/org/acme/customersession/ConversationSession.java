package org.acme.customersession;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "conversation_sessions")
public class ConversationSession extends PanacheEntity {

    @Column(name = "session_id", nullable = false)
    public String sessionId;

    @Column(name = "user_id", nullable = false)
    public String userId;

    @Column(name = "conversation_details", columnDefinition = "TEXT")
    public String conversationDetails;

    @Column(name = "created_at", nullable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
