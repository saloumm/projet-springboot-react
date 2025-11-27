package com.tonprojet.gestionetudiants.controller;

import com.tonprojet.gestionetudiants.entity.AppUser;
import com.tonprojet.gestionetudiants.repository.AppUserRepository;
import com.tonprojet.gestionetudiants.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private AppUserRepository repo;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder encoder; 

    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody AppUser user) {

        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );

        String username = authentication.getName();

        AppUser dbUser = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        String token = jwtUtil.generateToken(username);

        return Map.of(
                "token", token,
                "username", username,
                "role", dbUser.getRole()
        );
    }
}
