package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {
    // CRUD de base ok
    boolean existsByCodeAgence(int codeAgence);
    @Query("SELECT a FROM Agence a WHERE a.typeAgence = :typeAgence")
    List<Agence> findByTypeAgence(@Param("typeAgence") String typeAgence);
}
