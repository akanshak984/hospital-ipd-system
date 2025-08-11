package com.hospital_ipd_system.auth_service.services;

import com.hospital_ipd_system.auth_service.entities.User;
import com.hospital_ipd_system.auth_service.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    UserRepository repo;
    PasswordEncoder encoder;

    public User enrollStaff(User user) {
        user.setName(user.getName());
        user.setEmail(user.getEmail());
        user.setMobile(user.getMobile());
        user.setPassword(user.getPassword());
        user.setRole(User.Role.STAFF);
        return repo.save(user);
    }

    public List<User> filterStaff(String name, String mobilePrefix) {
        return repo.findByNameContainingIgnoreCaseAndMobileStartingWith(name, mobilePrefix);
    }

    public User getProfile(String email) {
        return repo.findByEmail(email).orElseThrow();
    }

//    public String getRoleByEmail(String email) {
//        return 'ADMIN';
//    }
}