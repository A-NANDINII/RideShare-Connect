package com.rideshare.feedbackservice.controller;

import com.rideshare.feedbackservice.entity.SafetyRecord;
import com.rideshare.feedbackservice.service.SafetyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/safety")
public class SafetyController {

    private final SafetyService service;

    public SafetyController(SafetyService service) {
        this.service = service;
    }

    @PostMapping
    public SafetyRecord save(@RequestBody SafetyRecord record) {
        return service.save(record);
    }

    @GetMapping("/check/{passengerId}")
    public boolean check(@PathVariable Long passengerId) {
        return service.isAllowed(passengerId);
    }
}
