package com.example.yo.day1.service.impl;

import com.example.yo.day1.domain.Entity.Course;
import com.example.yo.day1.repositories.CourseRepository;
import com.example.yo.day1.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    @Override
    public Course save(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course update(Long id, Course course) {
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        existing.setCourseCode(course.getCourseCode());
        existing.setName(course.getName());
        existing.setDescription(course.getDescription());
        existing.setTuitionFee(course.getTuitionFee());
        existing.setTotalSessions(course.getTotalSessions());
        existing.setIsActive(course.getIsActive());

        return courseRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }
}
