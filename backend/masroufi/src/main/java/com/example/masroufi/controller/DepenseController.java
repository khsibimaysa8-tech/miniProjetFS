package com.example.masroufi.controller;

import com.example.masroufi.model.Depense;
import com.example.masroufi.model.User;
import com.example.masroufi.service.DepenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/depenses")
public class DepenseController {

    @Autowired
    private DepenseService depenseService;

    // @AuthenticationPrincipal = l'utilisateur connecté (récupéré depuis le token par JwtFilter)

    @GetMapping
    public List<Depense> lister(@AuthenticationPrincipal User user) {
        return depenseService.lister(user);
    }

    @PostMapping
    public ResponseEntity<Depense> ajouter(@Valid @RequestBody Depense depense,
                                           @AuthenticationPrincipal User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(depenseService.ajouter(depense, user));   // 201
    }

    @PutMapping("/{id}")
    public Depense modifier(@PathVariable Long id, @Valid @RequestBody Depense depense,
                            @AuthenticationPrincipal User user) {
        return depenseService.modifier(id, depense, user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id, @AuthenticationPrincipal User user) {
        depenseService.supprimer(id, user);
        return ResponseEntity.noContent().build();      // 204 No Content
    }
}