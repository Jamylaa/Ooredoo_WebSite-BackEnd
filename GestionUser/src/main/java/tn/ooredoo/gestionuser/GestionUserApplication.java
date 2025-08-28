package tn.ooredoo.gestionuser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.UserRepository;
import tn.ooredoo.gestionuser.model.Role;
import tn.ooredoo.gestionuser.repository.RoleRepository;

import java.util.Arrays;
import java.util.Collections;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "tn.ooredoo.gestionuser.repository")
@EntityScan(basePackages = "tn.ooredoo.gestionuser.model")
public class GestionUserApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionUserApplication.class, args);
    }
    
    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        return args -> {
            // Create default roles if they don't exist
            createRoleIfNotExists(roleRepository, "ADMIN");
            createRoleIfNotExists(roleRepository, "CHEF_REGION");
            createRoleIfNotExists(roleRepository, "CHEF_ZONE");
            createRoleIfNotExists(roleRepository, "CHEF_SECTEUR");
            createRoleIfNotExists(roleRepository, "CHEF_POS");
            createRoleIfNotExists(roleRepository, "PARTNER");
            createRoleIfNotExists(roleRepository, "USER");
            
            // Check if admin user already exists
            if (!userRepository.findByUsername("admin").isPresent()) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                adminUser.setEmail("admin@ooredoo.tn");
                adminUser.setPassword(passwordEncoder.encode("admin123"));
                adminUser.setRole(roleRepository.findByName("ADMIN").orElseThrow());
                adminUser.setIsAdmin(true);
                adminUser.setIsPartner(false);
                adminUser.setCin(12345678);
                adminUser.setAddress("Tunis");
                userRepository.save(adminUser);
                System.out.println("Admin user created successfully");
            }


            // Check if partner user already exists
            if (!userRepository.findByUsername("partner").isPresent()) {
                User partnerUser = new User();
                partnerUser.setUsername("partner");
                partnerUser.setEmail("partner@ooredoo.tn");
                partnerUser.setPassword(passwordEncoder.encode("partner123"));
                partnerUser.setRole(roleRepository.findByName("PARTNER").orElseThrow());
                partnerUser.setIsAdmin(false);
                partnerUser.setIsPartner(true);
                partnerUser.setCin(87654321);
                partnerUser.setAddress("BenArous");
                userRepository.save(partnerUser);
                System.out.println("Partner user created successfully");
            }
            
            // Check if regular user already exists
            if (!userRepository.findByUsername("user").isPresent()) {
                User regularUser = new User();
                regularUser.setUsername("user");
                regularUser.setEmail("user@ooredoo.tn");
                regularUser.setPassword(passwordEncoder.encode("user123"));
                regularUser.setRole(roleRepository.findByName("USER").orElseThrow());
                regularUser.setIsAdmin(false);
                regularUser.setIsPartner(false);
                regularUser.setCin(11111111);
                regularUser.setAddress("Medina");
                userRepository.save(regularUser);
                System.out.println("Regular user created successfully");
            }
        };
    }
    
    private void createRoleIfNotExists(RoleRepository roleRepository, String roleName) {
        if (!roleRepository.findByName(roleName).isPresent()) {
            Role role = new Role();
            role.setName(roleName);
            roleRepository.save(role);
            System.out.println("Role " + roleName + " created successfully");
        }
    }
    
    @Bean
    public CorsFilter corsFilter() {
        final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        final CorsConfiguration config = new CorsConfiguration();

        // Allow all origins, headers, and methods
        config.setAllowCredentials(true);
        config.setAllowedOriginPatterns(Collections.singletonList("*"));
        config.setAllowedHeaders(Arrays.asList("Origin", "Content-Type", "Accept", "Authorization", "X-Requested-With"));
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));

        // This is important for preflight requests
        config.setMaxAge(3600L);

        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}