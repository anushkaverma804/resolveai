package com.app.resolveai.config;
import com.app.resolveai.entity.Role;
import com.app.resolveai.entity.User;
import com.app.resolveai.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            // 1. Create a Customer User
            User customer = User.builder()
                    .email("john.customer@gmail.com")
                    .password("password123") // Plaintext for now; we will encode this in Phase 4 (JWT)
                    .fullName("John Doe")
                    .role(Role.ROLE_CUSTOMER)
                    .build();

            // 2. Create a Support Agent User
            User agent = User.builder()
                    .email("sarah.agent@company.com")
                    .password("agent123")
                    .fullName("Sarah Jenkins")
                    .role(Role.ROLE_AGENT)
                    .build();

            // 3. Create an Admin User
            User admin = User.builder()
                    .email("admin@company.com")
                    .password("admin123")
                    .fullName("System Admin")
                    .role(Role.ROLE_ADMIN)
                    .build();

            userRepository.save(customer);
            userRepository.save(agent);
            userRepository.save(admin);

            System.out.println("✅ Test users initialized in MySQL database successfully!");
        }
    }
}
