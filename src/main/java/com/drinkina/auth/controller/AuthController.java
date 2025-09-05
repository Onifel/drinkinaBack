package com.drinkina.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.drinkina.auth.otpService.OtpService;
import com.drinkina.auth.entity.User;
import com.drinkina.auth.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "https://onifel.github.io/WebResponsiveDrinkina/")
public class AuthController {

    private final OtpService otpService;
    private final UserRepository userRepository;

    public AuthController(OtpService otpService, UserRepository userRepository) {
        this.otpService = otpService;
        this.userRepository = userRepository;
    }

    // --- Request OTP ---
    @PostMapping("/request-code")
    public ResponseEntity<?> requestCode(@RequestBody Map<String, String> payload) {
        String phone = payload.get("phone");
        String name = payload.get("name");
        String email = payload.get("email");

        if (phone == null || phone.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Phone number is required"));
        }

        String code = otpService.createAndSendCode(phone);
        if (code == null) {
            return ResponseEntity.status(500).body(Map.of("error", "Failed to generate OTP"));
        }

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Code sent successfully",
                "phone", phone,
                "name", name,
                "email", email,
                "otpCode", code
        ));
    }

    // --- Verify OTP ---
    @PostMapping("/verify-code")
    public ResponseEntity<?> verifyCode(@RequestBody Map<String, String> payload) {
        String phone = payload.get("phone");
        String code = payload.get("code");
        String name = payload.get("name");
        String email = payload.get("email");

        if (phone == null || code == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Phone and code are required"));
        }

        boolean verified = otpService.verifyCode(phone, code);
        if (!verified) {
            return ResponseEntity.status(400).body(Map.of("success", false, "error", "Invalid or expired code"));
        }

        // --- Find or create user ---
        User user = userRepository.findByPhone(phone).orElseGet(User::new);
        user.setPhone(phone);
        if (name != null && !name.isEmpty()) {
            user.setName(name);
        }
        if (email != null && !email.isEmpty()) {
            user.setEmail(email);
        }
        userRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Verified successfully");
        response.put("userId", user.getId());
        response.put("phone", user.getPhone());
        response.put("name", user.getName() != null ? user.getName() : "");
        response.put("email", user.getEmail() != null ? user.getEmail() : "");

        return ResponseEntity.ok(response);
    }

    // --- Update User Profile ---
    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        return userRepository.findById(id)
                .map(user -> {
                    if (updatedUser.getName() != null && !updatedUser.getName().isEmpty()) {
                        user.setName(updatedUser.getName());
                    }
                    if (updatedUser.getPhone() != null && !updatedUser.getPhone().isEmpty()) {
                        user.setPhone(updatedUser.getPhone());
                    }
                    if (updatedUser.getEmail() != null && !updatedUser.getEmail().isEmpty()) {
                        user.setEmail(updatedUser.getEmail());
                    }
                    userRepository.save(user);
                    Map<String, Object> response = new HashMap<>();
                    response.put("success", true);
                    response.put("message", "User updated successfully");
                    response.put("user", user);
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.status(404).body(Map.of("error", "User not found")));
    }

}
