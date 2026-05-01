package com.example.yo.day1.domain.Entity;

import com.example.yo.day1.domain.enums.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Teacher extends AuditableEntity {

    @Column(columnDefinition = "varchar(100)", nullable = false)
    private String fullName;

    @Column(columnDefinition = "varchar(20)", unique = true)
    private String phone;

    @Column(columnDefinition = "varchar(150)", unique = true)
    private String email;

    @Column(columnDefinition = "varchar(100)")
    private String specialization;  // Chuyên môn

    @Column(columnDefinition = "varchar(50)")
    private String degree;          // Bằng cấp (Bachelor, Master, PhD...)

    private int experienceYears;

    private byte isActive;
}
