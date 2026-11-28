package com.example.masroufi.service;

import com.example.masroufi.exception.ApiException;
import com.example.masroufi.model.Depense;
import com.example.masroufi.model.User;
import com.example.masroufi.repository.DepenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepenseService {

    @Autowired
    private DepenseRepository depenseRepository;

    // Les dépenses de l'utilisateur connecté seulement
    public List<Depense> lister(User user) {
        return depenseRepository.findByUserIdOrderByDateDesc(user.getId());
    }

    public Depense ajouter(Depense depense, User user) {
        depense.setId(null);          // ajout → nouvel id
        depense.setUser(user);        // propriétaire = user du token
        return depenseRepository.save(depense);
    }

    public Depense modifier(Long id, Depense nouvelle, User user) {
        Depense d = trouver(id, user);
        d.setMontant(nouvelle.getMontant());
        d.setDescription(nouvelle.getDescription());
        d.setCategorie(nouvelle.getCategorie());
        d.setDate(nouvelle.getDate());
        return depenseRepository.save(d);
    }

    public void supprimer(Long id, User user) {
        depenseRepository.delete(trouver(id, user));
    }

    // Trouver une dépense + vérifier qu'elle appartient à l'utilisateur
    private Depense trouver(Long id, User user) {
        Depense d = depenseRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Dépense introuvable"));      // 404
        if (!d.getUser().getId().equals(user.getId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Cette dépense ne vous appartient pas");       // 403
        }
        return d;
    }
}