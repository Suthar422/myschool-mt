package com.my.school.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "staffs",
uniqueConstraints = {
    @UniqueConstraint(name = "uq_staffs_tenant_id", columnNames = {"tenant_id", "id"}),
    @UniqueConstraint(name = "uq_staffs_tenant_user", columnNames = {"tenant_id", "user_id"}),
    @UniqueConstraint(name = "uq_staffs_tenant_employee", columnNames = {"tenant_id", "employee_code"})
})

@Setter
@Getter
@NoArgsConstructor
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "employee_code", nullable = false, length = 40)
    private String employeeCode;

    @Column(name = "designation", nullable = true, length = 100)
    private String designation;

    @Column(name = "department", nullable = true, length = 100)
    private String department;

    @Column(name = "joining_date", nullable = true)
    private LocalDate joiningDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 24)
    private StaffStatus status = StaffStatus.ACTIVE;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime updatedAt;


}
