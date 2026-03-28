package com.example.spring_security_jpa.config;


import com.example.spring_security_jpa.entities.Role;
import com.example.spring_security_jpa.entities.User;
import com.example.spring_security_jpa.repositories.RoleRepository;
import com.example.spring_security_jpa.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

@Configuration
public class DatabaseInitializer {

    @Bean
    public CommandLineRunner initDatabase(RoleRepository roleRepository,
                                          UserRepository userRepository,
                                          PasswordEncoder passwordEncoder) {
        return args -> {
            if (roleRepository.count() == 0) {
                Role roleUser = new Role(null, "ROLE_USER");
                Role roleAdmin = new Role(null, "ROLE_ADMIN");
                roleRepository.saveAll(List.of(roleUser, roleAdmin));

                User user = new User(null, "user", passwordEncoder.encode("user123"), true, List.of(roleUser));
                User admin = new User(null, "admin", passwordEncoder.encode("admin123"), true, List.of(roleAdmin));
                User superAdmin = new User(null, "superadmin", passwordEncoder.encode("super123"), true, List.of(roleAdmin, roleUser));

                userRepository.saveAll(List.of(user, admin, superAdmin));

                System.out.println("=== Données initiales créées ===");
                System.out.println("Utilisateur: user / user123 (ROLE_USER)");
                System.out.println("Administrateur: admin / admin123 (ROLE_ADMIN)");
                System.out.println("Super Admin: superadmin / super123 (ROLE_ADMIN, ROLE_USER)");
            }
        };
    }
}
