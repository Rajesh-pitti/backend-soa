package com.mvt.authservice.controller;import java.nio.charset.StandardCharsets;import java.util.*;import javax.crypto.SecretKey;import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;import org.springframework.beans.factory.annotation.*;import org.springframework.http.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;import com.mvt.authservice.model.User;import com.mvt.authservice.repo.UserRepository;import jakarta.validation.Valid;import jakarta.validation.constraints.NotBlank;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final SecretKey key;

    public AuthController(UserRepository repo, PasswordEncoder encoder,
                          @Value("${security.jwt.secret}") String secret) {
        this.repo = repo;
        this.encoder = encoder;
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    record Credentials(@NotBlank String username, @NotBlank String password) {}

    @PostMapping("/register")
    ResponseEntity<?> register(@Valid @RequestBody Credentials credentials) {
        if (repo.findByUsername(credentials.username()).isPresent()) {
            return ResponseEntity.status(409).body(Map.of("error", "username already exists"));
        }
        User user = new User();
        user.setUsername(credentials.username());
        user.setPassword(encoder.encode(credentials.password()));
        repo.save(user);
        return ResponseEntity.status(201).body(Map.of("username", user.getUsername()));
    }

    @PostMapping("/login")
    ResponseEntity<?> login(@Valid @RequestBody Credentials credentials) {
        User user = repo.findByUsername(credentials.username()).orElse(null);
        if (user == null || !encoder.matches(credentials.password(), user.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid credentials"));
        }
        String token = Jwts.builder().subject(user.getUsername()).claim("role", user.getRole())
                .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(key).compact();
        return ResponseEntity.ok(Map.of("token", token));
    }

    @GetMapping("/validate")
    Map<String, Object> validate(
            @org.springframework.security.core.annotation.AuthenticationPrincipal
            org.springframework.security.oauth2.jwt.Jwt jwt) {
        return Map.of("valid", true, "username", jwt.getSubject());
    }
}