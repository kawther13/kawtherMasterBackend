package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Pack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackRepository extends JpaRepository<Pack, Long> {
    boolean existsByName(String name);
}
