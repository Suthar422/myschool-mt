package com.my.school.dto;

import jakarta.validation.constraints.*;

public record AdminRegistrationRequest(

        @NotBlank
        String firstName,

        String lastName,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 4, max = 100)
        String username,


        @NotBlank
        @Size(min = 4, max = 50)
        String password

) {}

/*
Notice that we are not collecting the permanent password yet.
We'll handle secure activation and password setup separately.
 */
