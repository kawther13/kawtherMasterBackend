package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Concerner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConcernerRepository extends JpaRepository<Concerner, Long> {
}
