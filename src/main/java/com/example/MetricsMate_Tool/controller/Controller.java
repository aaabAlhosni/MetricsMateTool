package com.example.MetricsMate_Tool.controller;

import com.example.MetricsMate_Tool.module.Module;
import com.example.MetricsMate_Tool.services.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metrics")
public class Controller {

    private final Services services;

    @Autowired
    public Controller(Services services) {
        this.services = services;
    }

    @PostMapping("/convert")
    public ResponseEntity<Module> convertPost(@RequestBody Module input) {
        return ResponseEntity.ok(services.convert(input));
    }

    @GetMapping("/convert")
    public ResponseEntity<Module> convertGet(
            @RequestParam String metricsType,
            @RequestParam String convertedMetricType,
            @RequestParam double metricsValue) {
        Module input = new Module(metricsType, convertedMetricType, metricsValue, 0.0);
        return ResponseEntity.ok(services.convert(input));
    }

}
