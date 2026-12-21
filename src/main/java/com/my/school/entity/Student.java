package com.my.school.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "students",
uniqueConstraints = {
    @UniqueConstraint(name = "uq_students_tenant_id", columnNames = {"tenant_id", "id"}),
    @UniqueConstraint(name = "uq_students_tenant_admission", columnNames = {"tenant_id", "admission_number"}),
    @UniqueConstraint(name = "uq_students_tenant_user", columnNames = {"tenant_id", "user_id"})
})

@Setter
@Getter
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId;

    @Column(name = "user_id", nullable = true)
    private Long userId;

    @Column(name = "admission_number", nullable = false, length = 50)
    private String admissionNumber;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = true, length = 100)
    private String lastName;

    @Column(name = "date_of_birth", nullable = true)
    private LocalDate dateOfBirth;

    @Column(name = "admission_date", nullable = true)
    private LocalDate admissionDate;

    @Column(name = "guardian_name", nullable = true, length = 150)
    private String guardianName;

    @Column(name = "guardian_phone", nullable = true, length = 30)
    private String guardianPhone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 24)
    private StudentStatus status = StudentStatus.ACTIVE;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime updatedAt;


}
