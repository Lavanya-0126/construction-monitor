package com.hello.construction_monitor.repository;

import com.hello.construction_monitor.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository 
    extends JpaRepository<Alert, Integer> {
}