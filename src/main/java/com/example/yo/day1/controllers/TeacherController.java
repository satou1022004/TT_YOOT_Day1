package com.example.yo.day1.controllers;

import com.example.yo.day1.domain.Entity.Teacher;
import com.example.yo.day1.service.TeacherService;
import com.example.yo.day1.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Teacher>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(teacherService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getById(@PathVariable Long id) {
        Optional<Teacher> teacher = teacherService.findById(id);
        if (teacher.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(teacher.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Teacher not found with id: " + id));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Teacher>> create(@RequestBody Teacher teacher) {
        Teacher saved = teacherService.save(teacher);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Teacher created successfully", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> update(@PathVariable Long id,
                                                 @RequestBody Teacher teacher) {
        Optional<Teacher> existing = teacherService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Teacher not found with id: " + id));
        }
        Teacher updated = teacherService.update(id, teacher);
        return ResponseEntity.ok(ApiResponse.success("Teacher updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> delete(@PathVariable Long id) {
        Optional<Teacher> existing = teacherService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Teacher not found with id: " + id));
        }
        teacherService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.successMessage("Teacher deleted successfully"));
    }
}