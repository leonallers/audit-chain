package de.leonallers.auditchain.service;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;

@Component
public class EntryHasher {

    public static final String GENESIS_HASH = "0".repeat(64);

    public String createHash(int position, String source, String eventType, String payload, Instant creationTime,
            String hashBefore) {
        MessageDigest digest = createSha256Instance();
        digest.update(String.valueOf(position).getBytes(StandardCharsets.UTF_8));
        digest.update(source.getBytes(StandardCharsets.UTF_8));
        digest.update(eventType.getBytes(StandardCharsets.UTF_8));
        digest.update(payload.getBytes(StandardCharsets.UTF_8));
        digest.update(creationTime.toString().getBytes(StandardCharsets.UTF_8));
        digest.update(hashBefore.getBytes(StandardCharsets.UTF_8));
        byte[] hashBytes = digest.digest();
        return HexFormat.of().formatHex(hashBytes);
    }

    private MessageDigest createSha256Instance() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("while creating sha-256 algorithm", ex);
        }
    }
}
