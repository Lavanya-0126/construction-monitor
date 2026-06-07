package com.hello.construction_monitor.repository;

import com.hello.construction_monitor.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository 
    extends JpaRepository<Equipment, Integer> {
}