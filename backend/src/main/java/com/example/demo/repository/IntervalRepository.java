package com.example.demo.repository;

import com.example.demo.entity.Interval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IntervalRepository extends JpaRepository<Interval, Long> {
    @Query("SELECT i FROM Interval i WHERE (:start < i.end AND :end > i.start)")
    List<Interval> findOverlapping(int start, int end);
}
