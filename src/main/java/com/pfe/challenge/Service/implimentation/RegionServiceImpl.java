package com.pfe.challenge.Service.implimentation;

import com.pfe.challenge.Model.Region;
import com.pfe.challenge.Repository.RegionRepository;
import com.pfe.challenge.Service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionServiceImpl implements RegionService {
    @Autowired
    private RegionRepository regionRepository;

    @Override
    public Region saveRegion(Region region) {
        if (regionRepository.existsByName(region.getName())) {
            throw new RuntimeException("Cette région existe déjà !");
        }
        return regionRepository.save(region);
    }

    @Override
    public List<Region> getAllRegions() {
        return regionRepository.findAll();
    }

    @Override
    public Region getRegionById(Long id) {
        return regionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Région non trouvée !"));
    }

    @Override
    public Region updateRegion(Long id, Region region) {
        Region existing = getRegionById(id);
        existing.setName(region.getName());
        return regionRepository.save(existing);
    }

    @Override
    public void deleteRegion(Long id) {
        if (!regionRepository.existsById(id)) {
            throw new RuntimeException("Région non trouvée !");
        }
        regionRepository.deleteById(id);
    }
}
