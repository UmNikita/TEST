package com.example.demo.controllers;

import com.example.demo.entity.Interval;
import com.example.demo.sevices.IntervalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/intervals")
public class IntervalController {

    private final IntervalService service;

    public IntervalController(IntervalService service) {
        this.service = service;
    }

    @GetMapping
    public List<Interval> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Interval create(@RequestBody Interval interval) {
        return service.create(interval);
    }
}