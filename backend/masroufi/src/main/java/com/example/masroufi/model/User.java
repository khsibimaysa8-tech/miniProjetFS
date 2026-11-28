package com.example.masroufi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

// @Getter @Setter (mouch @Data) : @Data f relation bidirectionnelle ya3mel boucle infinie
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Column(unique = true)          // email unique f MySQL
    private String email;

    private String password;        // HACHÉ avec BCrypt (jamais en clair)
    private double salaire;
    private String role;            // "USER"

    // Relation : 1 User ← plusieurs Depenses
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Depense> depenses;
}