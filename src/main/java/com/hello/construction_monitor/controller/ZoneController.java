package com.hello.construction_monitor.controller;

import com.hello.construction_monitor.model.Zone;
import com.hello.construction_monitor.service.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/zones")
@CrossOrigin(origins = "*")
public class ZoneController {
    @Autowired
    ZoneService service;

    @GetMapping
    public List<Zone> getAll() {
        return service.getAllZones();
    }

    @PostMapping
    public Zone add(@RequestBody Zone z) {
        return service.addZone(z);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteZone(id);
    }
}