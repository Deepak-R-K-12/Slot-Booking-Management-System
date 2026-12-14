package com.slotbooking.config;

import com.slotbooking.model.Role;
import com.slotbooking.model.User;
import com.slotbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class ManagerSeeder {

    // Creates the first MANAGER account from environment variables
    @Bean
    CommandLineRunner seedManager(UserRepository users, PasswordEncoder encoder,
            @Value("${MANAGER_EMAIL:}") String email,
            @Value("${MANAGER_PASSWORD:}") String password) {
        return args -> {
            String e = email.toLowerCase();
            if (!e.isBlank() && !password.isBlank() && !users.existsByEmail(e)) {
                users.save(new User("Manager", e, encoder.encode(password), Role.MANAGER));
            }
        };
    }
}
