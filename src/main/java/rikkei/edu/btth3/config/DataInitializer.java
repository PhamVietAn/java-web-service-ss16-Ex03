package rikkei.edu.btth3.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import rikkei.edu.btth3.model.entity.User;
import rikkei.edu.btth3.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("alice").isEmpty()) {
            User alice = new User(
                    "alice",
                    passwordEncoder.encode("password123"),
                    "USER",
                    true
            );

            userRepository.save(alice);
        }

        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    "ADMIN",
                    true
            );

            userRepository.save(admin);
        }
    }
}
