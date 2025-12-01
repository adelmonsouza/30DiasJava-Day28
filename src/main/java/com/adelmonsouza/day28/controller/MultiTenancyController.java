package com.adelmonsouza.day28.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/multitenancy")
public class MultiTenancyController {

    @GetMapping
    public ResponseEntity<Map<String, String>> getInfo() {
        return ResponseEntity.ok(Map.of(
            "status", "success",
            "message", "MultiTenancy endpoint - Day 28",
            "day", "28"
        ));
    }
}
