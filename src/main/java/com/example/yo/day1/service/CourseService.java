package com.example.yo.day1.service;

import com.example.yo.day1.domain.Entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> findAll();

    Optional<Course> findById(Long id);

    Course save(Course course);

    Course update(Long id, Course course);

    void deleteById(Long id);
}
