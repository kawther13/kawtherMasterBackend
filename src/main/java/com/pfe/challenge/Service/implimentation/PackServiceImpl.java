package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Pack;
import com.pfe.challenge.Repository.PackRepository;
import com.pfe.challenge.Service.PackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackServiceImpl implements PackService {
    @Autowired
    private PackRepository packRepository;

    @Override
    public Pack savePack(Pack pack) {
        if (packRepository.existsByName(pack.getName())) {
            throw new RuntimeException("Pack name already exists");
        }
        return packRepository.save(pack);
    }

    @Override
    public Pack getPackById(Long id) {
        return packRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pack not found with id " + id));
    }

    @Override
    public List<Pack> getAllPacks() {
        return packRepository.findAll();
    }

    @Override

    public Pack updatePack(Long id, Pack pack) {
        Pack existing = getPackById(id);
        existing.setName(pack.getName());
        // ✅ Ne pas faire existing.setProduit()
        return packRepository.save(existing);
    }


    @Override
    public void deletePack(Long id) {
        if (!packRepository.existsById(id)) {
            throw new RuntimeException("Pack not found with id " + id);
        }
        packRepository.deleteById(id);
    }
}

