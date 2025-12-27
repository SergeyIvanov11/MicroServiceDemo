package org.example.workstations.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.workstations.entity.Workstation;
import org.example.workstations.repository.WorkstationRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkstationService {

    private final WorkstationRepository workstationRepository;

    public Workstation findById(Long id) {
        Optional<Workstation> workstation = workstationRepository.findById(id);
        if (workstation.isPresent()) {
            log.info("Found workstation: {}", workstation.get());
            return workstation.get();
        } else {
            log.warn("Workstation not found for id: {}", id);
            return null;
        }
    }
}
