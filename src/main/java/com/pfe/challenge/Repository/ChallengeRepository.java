package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Challenge;

import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;
@Repository
public interface ChallengeRepository  extends JpaRepository<Challenge, Long> {

    Optional<Challenge> findByName(String name);

}