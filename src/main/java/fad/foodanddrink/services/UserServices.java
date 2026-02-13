package fad.foodanddrink.services;

import fad.foodanddrink.model.User;
import fad.foodanddrink.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;
@Service
public class UserServices {
    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // REGISTER LOGIC
    public String registerUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) return "Username exists!";
        if (userRepository.existsByEmail(user.getEmail())) return "Email exists!";

        user.setPassword(passwordEncoder.encode(user.getPassword())); // Password Hash လုပ်ခြင်း
        userRepository.save(user);
        return "User registered successfully!";
    }

    // LOGIN LOGIC
    public User authenticate(String email, String password) {
        System.out.println("Login attempt for: " + email);
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            System.out.println("User found in DB");
            User user = userOpt.get();
            boolean isMatch = passwordEncoder.matches(password, user.getPassword());
            System.out.println("Password match: " + isMatch);

            if (isMatch) {
                user.setLastLogin(LocalDateTime.now());
                return userRepository.save(user);
            }
        } else {
            System.out.println("User NOT found in DB");
        }
        return null;
    }
}