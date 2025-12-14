package com.rideshare.feedbackservice.repository;

import com.rideshare.feedbackservice.entity.SafetyRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SafetyRepository extends JpaRepository<SafetyRecord, Long> {
    SafetyRecord findByPassengerId(Long passengerId);
}
