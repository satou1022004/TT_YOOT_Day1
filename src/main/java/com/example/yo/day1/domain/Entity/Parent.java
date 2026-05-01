package com.example.yo.day1.domain.Entity;

import com.example.yo.day1.domain.enums.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Parent extends AuditableEntity {

    @Column(columnDefinition = "varchar(100)", nullable = false)
    private String fullName;

    @Column(columnDefinition = "varchar(20)", unique = true)
    private String phone;

    @Column(columnDefinition = "varchar(150)", unique = true)
    private String email;

    @Column(columnDefinition = "varchar(255)")
    private String address;

    @Column(columnDefinition = "varchar(20)")
    private String nationalId;  // CMND / CCCD

    private byte isActive;
}
