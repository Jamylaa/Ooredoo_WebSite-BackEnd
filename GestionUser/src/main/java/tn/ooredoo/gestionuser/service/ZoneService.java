package tn.ooredoo.gestionuser.service;

import tn.ooredoo.gestionuser.model.Zone;

import java.util.List;

public interface ZoneService {
    void assignChefZone(Long zoneId, Long userId);
    void removeChefZone(Long zoneId);
    List<Zone> getZonesByChef(Long userId);

    List<Zone> getZonesByRegionName(String name);
    Zone createZone(Zone zone);
     List<Zone> findByRegion_IdRegion(Long idRegion);  // ✅ Nom correct

}
