package de.leonallers.auditchain.service;

import de.leonallers.auditchain.persistence.AuditEntry;
import de.leonallers.auditchain.persistence.AuditRepository;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;

import java.time.Clock;
import java.time.Instant;
import java.util.Optional;

@Service
public class AuditService {

    private final AuditRepository auditRepository;
    private final EntryHasher entryHasher;
    private final Clock clock;

    public AuditService(AuditRepository auditRepository, EntryHasher entryHasher, Clock clock) {
        this.auditRepository = auditRepository;
        this.entryHasher = entryHasher;
        this.clock = clock;
    }

    // todo JsonNode to canonic notation and simplifying and temp values in creation of entry
    public AuditEntry auditIncident(String source, String eventType, JsonNode payload) {
        Instant currentTime = Instant.now(clock);
        AuditEntry auditEntry;
        String hash;
        Optional<AuditEntry> entryOptional = auditRepository.findFirstSortedByCreationTimeDescending();
        if (entryOptional.isEmpty()) {
            hash = entryHasher.createHash(1, source, eventType, payload.asString(), currentTime,
                    EntryHasher.GENESIS_HASH);
            auditEntry =
                    new AuditEntry(source, eventType, payload.asString(), currentTime, 1L, EntryHasher.GENESIS_HASH,
                            hash);
        } else {
            hash = entryHasher.createHash(1, source, eventType, payload.asString(), currentTime,
                    entryOptional.get().getHashBefore());
            auditEntry = new AuditEntry(source, eventType, payload.asString(), currentTime, 1L,
                    entryOptional.get().getHashBefore(), hash);
        }
        auditRepository.save(auditEntry);
        return auditEntry;
    }
}
