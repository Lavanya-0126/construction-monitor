package com.hello.construction_monitor.controller;

import com.hello.construction_monitor.model.Equipment;
import com.hello.construction_monitor.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin(origins = "*")
public class EquipmentController {
    @Autowired
    EquipmentService service;

    @GetMapping
    public List<Equipment> getAll() {
        return service.getAllEquipment();
    }

    @PostMapping
    public Equipment add(@RequestBody Equipment e) {
        return service.addEquipment(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteEquipment(id);
    }
}