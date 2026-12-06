package de.leonallers.auditchain.persistance;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuditRepository extends JpaRepository<AuditEntry, Long> {

    Optional<AuditEntry> findFirstSortedByCreationTimeDescending();
}
