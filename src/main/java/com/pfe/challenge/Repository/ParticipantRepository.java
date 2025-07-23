package com.pfe.challenge.Repository;


import com.pfe.challenge.Model.Agence;
import com.pfe.challenge.Model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    Optional<Participant> findByCodePar(String codePar);
    List<Participant> findByRole(String role);

}
