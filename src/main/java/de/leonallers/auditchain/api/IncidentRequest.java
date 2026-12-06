package de.leonallers.auditchain.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tools.jackson.databind.JsonNode;

public record IncidentRequest(@NotBlank @Size(min = 1, max = 25) String source,
                              @NotBlank @Size(min = 1, max = 25) String eventType,
                              @NotNull JsonNode payload) {
}
