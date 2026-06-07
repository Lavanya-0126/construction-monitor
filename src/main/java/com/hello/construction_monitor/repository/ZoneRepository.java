package com.hello.construction_monitor.repository;

import com.hello.construction_monitor.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZoneRepository 
    extends JpaRepository<Zone, Integer> {
}