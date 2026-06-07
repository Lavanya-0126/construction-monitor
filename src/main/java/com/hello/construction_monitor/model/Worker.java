package com.hello.construction_monitor.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "workers")
@Data
public class Worker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String role;
    private String phone;
    private String status;
}