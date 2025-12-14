package com.rideshare.feedbackservice.service;

import com.rideshare.feedbackservice.entity.SafetyRecord;
import com.rideshare.feedbackservice.repository.SafetyRepository;
import org.springframework.stereotype.Service;

@Service
public class SafetyService {

    private final SafetyRepository repository;

    public SafetyService(SafetyRepository repository) {
        this.repository = repository;
    }

    public SafetyRecord save(SafetyRecord record) {
        return repository.save(record);
    }

    public SafetyRecord getByPassengerId(Long passengerId) {
        return repository.findByPassengerId(passengerId);
    }

    public boolean isAllowed(Long passengerId) {
        SafetyRecord record = repository.findByPassengerId(passengerId);
        if (record == null) return true;
        if (Boolean.TRUE.equals(record.getBanned())) return false;
        return record.getRating() == null || record.getRating() >= 3.0;
    }
}
