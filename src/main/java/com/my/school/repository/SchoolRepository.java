package com.my.school.repository;

import com.my.school.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SchoolRepository extends JpaRepository<School, Long>{

    boolean existsBySchoolCode(String schoolCode);

    boolean existsByContactEmailIgnoreCase(String contactEmail);

    Optional<School> findBySchoolCode(String schoolCode);

}
