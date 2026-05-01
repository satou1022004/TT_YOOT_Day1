package com.example.yo.day1.service;

import com.example.yo.day1.domain.Entity.Teacher;

import java.util.List;
import java.util.Optional;

public interface TeacherService {

    List<Teacher> findAll();

    Optional<Teacher> findById(Long id);

    Teacher save(Teacher teacher);

    Teacher update(Long id, Teacher teacher);

    void deleteById(Long id);
}
