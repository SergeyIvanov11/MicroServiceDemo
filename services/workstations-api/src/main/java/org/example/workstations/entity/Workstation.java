package org.example.workstations.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "workstations")
public class Workstation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String address;
    @Enumerated(EnumType.STRING)
    private WorkstationType type;

    public enum WorkstationType {
        MACOS, WINDOWS, LINUX
    }
}
