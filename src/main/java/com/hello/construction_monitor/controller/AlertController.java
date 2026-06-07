package com.hello.construction_monitor.controller;

import com.hello.construction_monitor.model.Alert;
import com.hello.construction_monitor.service.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "*")
public class AlertController {
    @Autowired
    AlertService service;

    @GetMapping
    public List<Alert> getAll() {
        return service.getAllAlerts();
    }

    @PostMapping
    public Alert add(@RequestBody Alert a) {
        return service.addAlert(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteAlert(id);
    }
}