package com.varshh.moneytracker.common;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StatusController {

    @GetMapping("/api/v1/status")
    public Map<String, String> getStatus() {
        return Map.of("status", "running");
    }
}