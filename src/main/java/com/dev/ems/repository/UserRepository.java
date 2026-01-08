package com.dev.ems.repository;

import com.dev.ems.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // This method is what the Service is looking for!
    Optional<User> findByUsername(String username);

    // Extra helper you might need for registration later
    Boolean existsByUsername(String username);
}