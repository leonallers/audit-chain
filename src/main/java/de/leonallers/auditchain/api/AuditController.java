package de.leonallers.auditchain.api;

import de.leonallers.auditchain.service.AuditService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/incidents")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public void newIncident(@Valid @RequestBody IncidentRequest incidentRequest) {
        auditService.auditIncident(incidentRequest.source(), incidentRequest.eventType(), incidentRequest.payload());
    }
}
