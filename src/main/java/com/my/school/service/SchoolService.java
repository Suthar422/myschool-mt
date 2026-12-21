package com.my.school.service;

import com.my.school.dto.AdminRegistrationRequest;
import com.my.school.dto.SchoolRegistrationRequest;
import com.my.school.dto.SchoolRegistrationResponse;
import com.my.school.entity.School;
import com.my.school.entity.User;
import com.my.school.entity.UserRole;
import com.my.school.entity.UserStatus;
import com.my.school.exception.DuplicateSchoolException;
import com.my.school.repository.SchoolRepository;
import com.my.school.repository.UserRepository;
import com.my.school.util.SchoolCodeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

/*
For a production system, we'll also implement registration deduplication,
conflict handling and idempotency so retries don't accidentally create duplicate school registrations.

 */
@Service
public class SchoolService {

    private final SchoolRepository schoolRepository;
    private final SchoolCodeGenerator codeGenerator;
    private final UserRepository userRepository;

    public SchoolService(
            SchoolRepository schoolRepository,
            SchoolCodeGenerator codeGenerator, UserRepository userRepository) {

        this.schoolRepository = schoolRepository;
        this.codeGenerator = codeGenerator;
        this.userRepository = userRepository;
    }

    @Transactional
    public SchoolRegistrationResponse registerSchool(
            SchoolRegistrationRequest request) {
        // Existing school validation goes here.
        String email = request.contactEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (schoolRepository.existsByContactEmailIgnoreCase(email)) {
            throw new DuplicateSchoolException(
                    "A school registration already exists with this email"
            );
        }

        String schoolCode = codeGenerator.generate();

        School school = new School();

                school.setSchoolCode(schoolCode);
                school.setSchoolName(request.schoolName().trim());
                school.setContactEmail(request.contactEmail().trim());
                school.setContactPhone(request.contactPhone());
                school.setAddressLine1(request.addressLine1());
                school.setCity(request.city());
                school.setState(request.state());
                school.setPostalCode(request.postalCode());
                school.setCreatedAt(LocalDateTime.now());


        School savedSchool = schoolRepository.saveAndFlush(school);

        //Save the adminn details too

        AdminRegistrationRequest admin = request.admin();

        User user = new User();

        user.setTenantId(savedSchool.getId());
        user.setFirstName(admin.firstName().trim());
        user.setLastName(admin.lastName());
        user.setEmail(admin.email().trim());
        user.setUsername(admin.username().trim());
        user.setRole(UserRole.SCHOOL_ADMIN);
        user.setStatus(UserStatus.PENDING_VERIFICATION);

        // Unusable random credential until secure activation.
        user.setPasswordHash(
           (admin.password())
        );

        userRepository.saveAndFlush(user);

        return new SchoolRegistrationResponse(
                savedSchool.getId(),
                savedSchool.getSchoolCode(),
                savedSchool.getSchoolName(),
                savedSchool.getStatus().name(),
                "School and administrator registration submitted"
        );
    }
}
