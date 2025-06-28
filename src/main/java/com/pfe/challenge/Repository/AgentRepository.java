package com.pfe.challenge.Repository;

import com.pfe.challenge.Model.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Long> {

   @Query("SELECT a FROM Agent a WHERE a.region.name = :regionName")
   List<Agent> findByRegionName(@Param("regionName") String regionName);

}
