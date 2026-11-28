package com.example.masroufi.service;

import com.example.masroufi.dto.AuthResponse;
import com.example.masroufi.dto.LoginRequest;
import com.example.masroufi.dto.RegisterRequest;
import com.example.masroufi.exception.ApiException;
import com.example.masroufi.model.User;
import com.example.masroufi.repository.UserRepository;
import com.example.masroufi.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Inscription
    public AuthResponse register(RegisterRequest req) {
        // règle métier : email unique → sinon 409 Conflict
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new ApiException(HttpStatus.CONFLICT, "Cet email est déjà utilisé");
        }
        User user = new User();
        user.setNom(req.getNom());
        user.setEmail(req.getEmail());
        user.setSalaire(req.getSalaire());
        user.setPassword(passwordEncoder.encode(req.getPassword()));   // hachage BCrypt
        user.setRole("USER");
        userRepository.save(user);
        return reponse(user);
    }

    // Connexion
    public AuthResponse login(LoginRequest req) {
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect"));

        // on compare le mot de passe saisi avec le haché
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect");
        }
        return reponse(user);
    }

    // Construire la réponse avec le token
    private AuthResponse reponse(User user) {
        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getId(), user.getNom(),
                user.getEmail(), user.getSalaire(), user.getRole());
    }
}