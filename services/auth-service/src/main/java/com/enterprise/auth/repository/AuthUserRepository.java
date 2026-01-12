package com.enterprise.auth.repository;

import com.enterprise.auth.model.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for managing {@link AuthUser} entities.  Extends the Spring Data
 * {@link JpaRepository} to inherit a suite of CRUD methods.  Additional
 * lookup methods are defined for convenience.
 */
@Repository
public interface AuthUserRepository extends JpaRepository<AuthUser, Long> {
    Optional<AuthUser> findByUsername(String username);
}
