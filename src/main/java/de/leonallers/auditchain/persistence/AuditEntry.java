package de.leonallers.auditchain.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Entity
@Table(name = "audit_entries")
public class AuditEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String source;
    private String eventType;
    @JdbcTypeCode(SqlTypes.JSON)
    private String payload;
    private Instant creationTime;
    private Long chainPosition;
    private String hashBefore;
    private String hash;

    public AuditEntry(String source, String eventType, String payload, Instant creationTime, Long chainPosition,
            String hashBefore, String hash) {
        this.source = source;
        this.eventType = eventType;
        this.payload = payload;
        this.creationTime = creationTime;
        this.chainPosition = chainPosition;
        this.hashBefore = hashBefore;
        this.hash = hash;
    }

    protected AuditEntry() {
        // Required by JPA
    }

    public Long getChainPosition() {
        return chainPosition;
    }

    public Long getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public String getEventType() {
        return eventType;
    }

    public String getPayload() {
        return payload;
    }

    public Instant getCreationTime() {
        return creationTime;
    }

    public String getHashBefore() {
        return hashBefore;
    }

    public String getHash() {
        return hash;
    }
}
