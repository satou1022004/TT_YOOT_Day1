package com.example.yo.day1.service.impl;

import com.example.yo.day1.domain.Entity.Student;
import com.example.yo.day1.repositories.StudentRepository;
import com.example.yo.day1.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findByAll() {
        return studentRepository.findAll();
    }
}