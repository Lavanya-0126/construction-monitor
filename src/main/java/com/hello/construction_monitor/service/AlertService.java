package com.hello.construction_monitor.service;

import com.hello.construction_monitor.model.Alert;
import com.hello.construction_monitor.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlertService {
    @Autowired
    AlertRepository repo;

    public List<Alert> getAllAlerts() {
        return repo.findAll();
    }
    public Alert addAlert(Alert a) {
        return repo.save(a);
    }
    public void deleteAlert(int id) {
        repo.deleteById(id);
    }
}