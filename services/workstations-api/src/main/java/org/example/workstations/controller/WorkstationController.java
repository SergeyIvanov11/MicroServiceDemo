package org.example.workstations.controller;

import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.workstations.entity.Workstation;
import org.example.workstations.service.WorkstationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/workstations")
@RequiredArgsConstructor
public class WorkstationController {

    private final WorkstationService workstationService;

    private final Tracer tracer;

    @GetMapping("/{id}")
    public ResponseEntity<Workstation> getWorkstation(@PathVariable Long id) {
        String traceId = tracer.currentSpan().context().traceId();
        log.info("Getting workstation by id: {}, traceId: {}", id, traceId);
        return ResponseEntity.ok(workstationService.findById(id));
    }
}
