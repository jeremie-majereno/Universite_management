package com.university.backend.config;

import com.university.backend.entity.Admin;
import com.university.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        if (!userRepository.existsByEmail("admin@University.com")) {
            Admin admin = new Admin();
            admin.setName("Administrator");
            admin.setEmail("admin@University.com");
            admin.setPassword(passwordEncoder.encode("1234567890"));
            admin.setAdminNumber("ADMIN-001");
            userRepository.save(admin);
            log.info("Default admin account created: admin@University.com");
        }
    }
}
