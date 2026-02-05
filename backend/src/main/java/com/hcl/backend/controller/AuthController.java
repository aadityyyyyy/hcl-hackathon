package com.hcl.backend.controller;
import com.hcl.backend.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.hcl.backend.repository.UserRepository;
import com.hcl.backend.entity.User;
import java.util.Map;



@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // REGISTER
    @PostMapping("/register")
    public User register(@Valid @RequestBody User user) {

        // Hash password before saving
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        user.setRole("USER");  // default role

        return userRepository.save(user);
    }

    // LOGIN
    @PostMapping("/login")
public ResponseEntity<?> login (@RequestBody User loginRequest) {

    User user = userRepository.findByEmail(loginRequest.getEmail());

    if (user == null) {
        return ResponseEntity.status(401).body("User not found");
    }

    boolean passwordMatch = passwordEncoder.matches(
            loginRequest.getPassword(),
            user.getPassword()
    );

    if (!passwordMatch) {
        return ResponseEntity.status(401).body("Invalid Password");
    }

    // Generate JWT Token
    String token = JwtUtil.generateToken(user.getEmail(), user.getRole());


    return ResponseEntity.ok(Map.of("token", token));

    
}


}
