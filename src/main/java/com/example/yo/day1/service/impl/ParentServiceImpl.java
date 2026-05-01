package com.example.yo.day1.service.impl;

import com.example.yo.day1.domain.Entity.Parent;
import com.example.yo.day1.repositories.ParentRepository;
import com.example.yo.day1.service.ParentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {

    private final ParentRepository parentRepository;

    @Override
    public List<Parent> findAll() {
        return parentRepository.findAll();
    }

    @Override
    public Optional<Parent> findById(Long id) {
        return parentRepository.findById(id);
    }

    @Override
    public Parent save(Parent parent) {
        return parentRepository.save(parent);
    }

    @Override
    public Parent update(Long id, Parent parent) {
        Parent existing = parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent not found with id: " + id));

        existing.setFullName(parent.getFullName());
        existing.setPhone(parent.getPhone());
        existing.setEmail(parent.getEmail());
        existing.setAddress(parent.getAddress());
        existing.setNationalId(parent.getNationalId());
        existing.setIsActive(parent.getIsActive());

        return parentRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        parentRepository.deleteById(id);
    }
}
