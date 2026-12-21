package com.my.school.repository;
import com.my.school.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Long> {

    /*
    Remember our database constraint: UNIQUE (tenant_id, username)
    That allows the same username in different schools.
     */

    boolean existsByTenantIdAndUsername(
            Long tenantId,
            String username
    );
}