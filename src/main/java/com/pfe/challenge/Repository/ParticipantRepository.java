package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Agence;
import com.pfe.challenge.Model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {

}
