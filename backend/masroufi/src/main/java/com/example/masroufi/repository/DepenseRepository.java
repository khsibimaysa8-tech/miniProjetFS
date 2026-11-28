package com.example.masroufi.repository;

import com.example.masroufi.model.Depense;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepenseRepository extends JpaRepository<Depense, Long> {
    // "UserId" = user.id → les dépenses mte3 user, men l ajdid lel a9dam
    List<Depense> findByUserIdOrderByDateDesc(Long userId);
}