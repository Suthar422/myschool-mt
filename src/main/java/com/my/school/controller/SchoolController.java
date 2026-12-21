package com.my.school.controller;


import com.my.school.dto.SchoolRegistrationRequest;
import com.my.school.dto.SchoolRegistrationResponse;
import com.my.school.service.SchoolService;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/schools")
public class SchoolController {

    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping("/register")
    public ResponseEntity<SchoolRegistrationResponse> register(
            @Valid @RequestBody SchoolRegistrationRequest request) {

        SchoolRegistrationResponse response =
                schoolService.registerSchool(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
