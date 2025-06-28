package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Agent;


import java.util.List;
import java.util.Optional;


public interface AgentService {


    public List<Agent> getAllAgents() ;

    public Optional<Agent> getAgentById(Long id) ;

    // à créer si pas encore

    public Agent createAgent(Agent agent) ;


    public Agent updateAgent(Long id, Agent updatedAgent) ;

    public void deleteAgent(Long id) ;


}
