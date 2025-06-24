package com.pfe.challenge.Service;

import com.pfe.challenge.Model.Pack;

import java.util.List;

public interface PackService {

    Pack savePack(Pack pack);
    Pack getPackById(Long id);
    List<Pack> getAllPacks();
    Pack updatePack(Long id, Pack pack);
    void deletePack(Long id);
}
