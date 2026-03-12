package com.example.examen_parcial.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.examen_parcial.model.User;
import com.example.examen_parcial.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(UserRepository repo, PasswordEncoder encoder) {

        return args -> {

            if(repo.findByUsername("admin").isEmpty()){

                User admin = new User();

                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");

                repo.save(admin);

                System.out.println("Administrador creado");
            }

        };
    }
}