package com.example.yo.day1.repositories;

import com.example.yo.day1.domain.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface    CourseRepository extends JpaRepository<Course, Long> {
}
