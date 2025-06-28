package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Agent;
import com.pfe.challenge.Repository.AgentRepository;
import com.pfe.challenge.Service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgentServiceImpl implements AgentService {

    @Autowired
    private AgentRepository agentRepository;

    @Override
    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }

    @Override
    public Optional<Agent> getAgentById(Long id) {
        return agentRepository.findById(id);
    }

    @Override
    public Agent createAgent(Agent agent) {
        return agentRepository.save(agent);
    }

    @Override
    public Agent updateAgent(Long id, Agent updatedAgent) {
        return agentRepository.findById(id)
                .map(agent -> {
                    agent.setNom(updatedAgent.getNom());

                    // ajoutez d'autres champs à mettre à jour si nécessaire
                    return agentRepository.save(agent);
                })
                .orElseThrow(() -> new RuntimeException("Agent non trouvé avec l'ID: " + id));
    }

    @Override
    public void deleteAgent(Long id) {
        if (!agentRepository.existsById(id)) {
            throw new RuntimeException("Agent non trouvé avec l'ID: " + id);
        }
        agentRepository.deleteById(id);
    }
}
