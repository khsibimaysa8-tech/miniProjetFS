package com.example.masroufi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Depense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Validations : si invalide → 400 Bad Request automatiquement
    @Positive(message = "Le montant doit être supérieur à 0")
    private double montant;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    @NotBlank(message = "La catégorie est obligatoire")
    private String categorie;

    @NotNull(message = "La date est obligatoire")
    private LocalDate date;

    // Relation : plusieurs Depenses → 1 User (colonne user_id)
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore                      // ma nرجّaou pas l user f l JSON
    private User user;
}