package com.example.yo.day1.controllers;

import com.example.yo.day1.domain.Entity.Parent;
import com.example.yo.day1.service.ParentService;
import com.example.yo.day1.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
public class ParentController {

    private final ParentService parentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Parent>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(parentService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getById(@PathVariable Long id) {
        Optional<Parent> parent = parentService.findById(id);
        if (parent.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(parent.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Parent not found with id: " + id));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Parent>> create(@RequestBody Parent parent) {
        Parent saved = parentService.save(parent);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Parent created successfully", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> update(@PathVariable Long id,
                                                 @RequestBody Parent parent) {
        Optional<Parent> existing = parentService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Parent not found with id: " + id));
        }
        Parent updated = parentService.update(id, parent);
        return ResponseEntity.ok(ApiResponse.success("Parent updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> delete(@PathVariable Long id) {
        Optional<Parent> existing = parentService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Parent not found with id: " + id));
        }
        parentService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.successMessage("Parent deleted successfully"));
    }
}