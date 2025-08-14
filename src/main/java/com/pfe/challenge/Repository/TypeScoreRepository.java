package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.TypeScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeScoreRepository extends JpaRepository<TypeScore, Long> {}
