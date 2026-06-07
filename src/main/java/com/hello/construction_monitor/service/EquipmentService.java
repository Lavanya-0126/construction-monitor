package com.hello.construction_monitor.service;

import com.hello.construction_monitor.model.Equipment;
import com.hello.construction_monitor.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EquipmentService {
    @Autowired
    EquipmentRepository repo;

    public List<Equipment> getAllEquipment() {
        return repo.findAll();
    }
    public Equipment addEquipment(Equipment e) {
        return repo.save(e);
    }
    public void deleteEquipment(int id) {
        repo.deleteById(id);
    }
}