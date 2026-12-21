package com.my.school.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "schools",
uniqueConstraints = {
    @UniqueConstraint(name = "uq_school_code", columnNames = {"school_code"})
})

@Getter
@Setter
@NoArgsConstructor
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "school_code", nullable = false, length = 24)
    private String schoolCode;

    @Column(name = "school_name", nullable = false, length = 160)
    private String schoolName;

    @Column(name = "contact_email", nullable = false, length = 254)
    private String contactEmail;

    @Column(name = "contact_phone", nullable = true, length = 30)
    private String contactPhone;

    @Column(name = "address_line1", nullable = true, length = 250)
    private String addressLine1;

    @Column(name = "city", nullable = true, length = 100)
    private String city;

    @Column(name = "state", nullable = true, length = 100)
    private String state;

    @Column(name = "postal_code", nullable = true, length = 20)
    private String postalCode;

    @Column(name = "country_code", nullable = false, length = 2)
    private String countryCode = "IN";

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 24)
    private SchoolStatus status = SchoolStatus.PENDING;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime updatedAt;

}
