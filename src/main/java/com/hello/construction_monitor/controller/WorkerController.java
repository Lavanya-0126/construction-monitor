package com.hello.construction_monitor.controller;

import com.hello.construction_monitor.model.Worker;
import com.hello.construction_monitor.service.WorkerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/workers")
@CrossOrigin(origins = "*")
public class WorkerController {
    @Autowired
    WorkerService service;

    @GetMapping
    public List<Worker> getAll() {
        return service.getAllWorkers();
    }

    @PostMapping
    public Worker add(@RequestBody Worker w) {
        return service.addWorker(w);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteWorker(id);
    }
}