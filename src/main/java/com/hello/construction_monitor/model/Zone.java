package com.hello.construction_monitor.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "zones")
@Data
public class Zone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String zoneName;
    private String zoneType;
    private String siteLocation;
}