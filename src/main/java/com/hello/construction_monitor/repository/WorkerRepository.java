package com.hello.construction_monitor.repository;

import com.hello.construction_monitor.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository 
    extends JpaRepository<Worker, Integer> {
}