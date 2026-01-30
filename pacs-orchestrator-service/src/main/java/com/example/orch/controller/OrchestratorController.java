package com.example.orch.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.orch.service.OrchestratorService;

@RestController
@RequestMapping("/api/v1/orchestrator")
public class OrchestratorController {

    private final OrchestratorService service;

    public OrchestratorController(OrchestratorService service) { this.service = service; }

    @PostMapping("/validate")
    public ResponseEntity<String> validatePacs(@RequestBody String pacsXml) {
        try {
            String response = service.validateAndRespond(pacsXml);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
