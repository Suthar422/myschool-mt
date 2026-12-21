package com.my.school.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SchoolRegistrationRequest(

        @NotBlank(message = "School name is required")
        @Size(max = 160)
        String schoolName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email address")
        String contactEmail,

        String contactPhone,

        String addressLine1,

        String city,

        String state,

        String postalCode,

        @Valid AdminRegistrationRequest admin


) {}