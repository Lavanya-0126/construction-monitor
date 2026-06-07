package com.hello.construction_monitor.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "equipment")
@Data
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String equipmentName;
    private String equipmentType;
    private String status;
    private int assignedZoneId;
}