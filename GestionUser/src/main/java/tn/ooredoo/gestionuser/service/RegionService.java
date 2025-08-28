package tn.ooredoo.gestionuser.service;

import tn.ooredoo.gestionuser.model.Region;

import java.util.List;

public interface RegionService {
    void assignChefRegion(Long idRegion, Long idUSer);
    void removeChefRegion(Long idRegion);
    List<Region> getRegionsByChef(Long idUSer);
    List<Region> getAllRegions();
    Region createRegion(Region region);
}