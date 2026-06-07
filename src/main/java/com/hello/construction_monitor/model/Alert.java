package com.hello.construction_monitor.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Data
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int workerId;
    private int zoneId;
    private String alertMessage;
    private LocalDateTime alertTime;
    private String severity;
}