package com.hello.construction_monitor.service;

import com.hello.construction_monitor.model.Worker;
import com.hello.construction_monitor.repository.WorkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorkerService {
    @Autowired
    WorkerRepository repo;

    public List<Worker> getAllWorkers() {
        return repo.findAll();
    }
    public Worker addWorker(Worker w) {
        return repo.save(w);
    }
    public void deleteWorker(int id) {
        repo.deleteById(id);
    }
}