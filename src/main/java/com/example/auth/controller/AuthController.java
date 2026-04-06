package com.example.auth.controller;

import com.example.auth.dto.LoginRequest;
import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;
import com.example.auth.security.JwtUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public AuthController(UserRepository userRepository, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String password = req.get("password");

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        userRepository.save(user);
        return "REGISTERED";
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody LoginRequest req){
        User user = userRepository.findByEmail(req.getEmail());
        if(user == null || !user.getPassword().equals(req.getPassword())){
            throw new RuntimeException("Invalid");
        }

        String token = jwtUtils.generateToken(user.getEmail());
        return Map.of("token", token);
    }
}
