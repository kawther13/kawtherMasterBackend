package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Region;


import java.util.List;

public interface RegionService {
    Region saveRegion(Region region);
    List<Region> getAllRegions();
    Region getRegionById(Long id);
    Region updateRegion(Long id, Region region);
    void deleteRegion(Long id);
}
