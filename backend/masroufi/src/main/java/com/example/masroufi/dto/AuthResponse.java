package com.example.masroufi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Ce que l'Angular reçoit après login/inscription : token + infos (sans password)
@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long id;
    private String nom;
    private String email;
    private double salaire;
    private String role;
}