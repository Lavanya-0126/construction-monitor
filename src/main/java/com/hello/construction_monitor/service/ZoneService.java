package com.hello.construction_monitor.service;

import com.hello.construction_monitor.model.Zone;
import com.hello.construction_monitor.repository.ZoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ZoneService {
    @Autowired
    ZoneRepository repo;

    public List<Zone> getAllZones() {
        return repo.findAll();
    }
    public Zone addZone(Zone z) {
        return repo.save(z);
    }
    public void deleteZone(int id) {
        repo.deleteById(id);
    }
}