package com.example.yo.day1.service.impl;

import com.example.yo.day1.domain.Entity.Teacher;
import com.example.yo.day1.repositories.TeacherRepository;
import com.example.yo.day1.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    @Override
    public Optional<Teacher> findById(Long id) {
        return teacherRepository.findById(id);
    }

    @Override
    public Teacher save(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher update(Long id, Teacher teacher) {
        Teacher existing = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));

        existing.setFullName(teacher.getFullName());
        existing.setPhone(teacher.getPhone());
        existing.setEmail(teacher.getEmail());
        existing.setSpecialization(teacher.getSpecialization());
        existing.setDegree(teacher.getDegree());
        existing.setExperienceYears(teacher.getExperienceYears());
        existing.setIsActive(teacher.getIsActive());

        return teacherRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        teacherRepository.deleteById(id);
    }
}
