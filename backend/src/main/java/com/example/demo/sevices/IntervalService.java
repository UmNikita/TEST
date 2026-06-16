package com.example.demo.sevices;

import com.example.demo.entity.Interval;
import com.example.demo.repository.IntervalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IntervalService {
    private final IntervalRepository repository;

    public IntervalService(IntervalRepository repo) {
        this.repository = repo;
    }

    public List<Interval> getAll() {
        return repository.findAll();
    }

    public Interval create(Interval interval) {

        if (interval.getStart() >= interval.getEnd()) {
            throw new IllegalArgumentException("'start' должен быть меньше чем 'end'");
        }

        if (interval.getStart() < 0 || interval.getEnd() > 86400) {
            throw new IllegalArgumentException("Диапозон должен быть 0-86400");
        }

        var overlaps = repository.findOverlapping(interval.getStart(), interval.getEnd());

        if (!overlaps.isEmpty()) {
            throw new RuntimeException("Интервалы пересекаются");
        }

        return repository.save(interval);
    }
}
