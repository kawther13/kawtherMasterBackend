package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Recherche par username
    Optional<User> findByUsername(String username);

    // Recherche par email (utilisé dans l'authentification)
    Optional<User> findByEmail(String email);

    // Vérifie l'existence d'un utilisateur avec un email donné
    boolean existsByEmail(String email);
}
