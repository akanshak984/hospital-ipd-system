package com.hospital_ipd_system.auth_service.repositories;
import com.hospital_ipd_system.auth_service.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByNameContainingIgnoreCaseAndMobileStartingWith(String name, String mobile);
}