package tn.ooredoo.gestionuser.service.impl;

import org.springframework.stereotype.Service;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.model.Zone;
import tn.ooredoo.gestionuser.repository.UserRepository;
import tn.ooredoo.gestionuser.repository.ZoneRepository;
import tn.ooredoo.gestionuser.repository.RegionRepository;
import tn.ooredoo.gestionuser.service.UserService;
import tn.ooredoo.gestionuser.service.ZoneService;

import java.util.List;
@Service
public class ZoneServiceImpl implements ZoneService {
    private final ZoneRepository zoneRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final RegionRepository regionRepository;

    public ZoneServiceImpl(ZoneRepository zoneRepository,
                           UserRepository userRepository,
                           UserService userService,
                           RegionRepository regionRepository) {
        this.zoneRepository = zoneRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.regionRepository = regionRepository;
    }

    @Override
    public void assignChefZone(Long idZone, Long idUser) {
        Zone zone = zoneRepository.findById(idZone)
                .orElseThrow(() -> new RuntimeException("Zone not found"));
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (userService.isAlreadyChef(user)) {
            throw new IllegalStateException("Cet utilisateur est déjà chef d'une autre entité. Veuillez choisir un autre utilisateur."); }

        zone.setChefZone(user);
        zoneRepository.save(zone);
    }

    @Override
    public void removeChefZone(Long idZone) {
        Zone zone = zoneRepository.findById(idZone)
                .orElseThrow(() -> new RuntimeException("Zone not found"));
        zone.setChefZone(null);
        zoneRepository.save(zone);    }

    @Override
    public List<Zone> getZonesByChef(Long idUser) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return zoneRepository.findByChefZone(user);  }

    @Override
    public List<Zone> getZonesByRegionName(String name) {
        return zoneRepository.findByRegionName(name);    }

    @Override
    public Zone createZone(Zone zone) {
        // Nettoyer le nom (trim + lowercase)
        String cleanedName = zone.getName().trim().toLowerCase();

        // Vérifier unicité avec nettoyage
        if (zoneRepository.existsByNameIgnoreCaseTrimmed(cleanedName)) {
            throw new IllegalArgumentException("Une zone avec ce nom existe déjà.");
        }

        // Vérifier que la région existe
        if (zone.getRegion() == null || zone.getRegion().getIdRegion() == null) {
            throw new IllegalArgumentException("La région doit être spécifiée.");
        }

        // Charger la région depuis la BDD
        var regionOpt = regionRepository.findById(zone.getRegion().getIdRegion());
        if (regionOpt.isEmpty()) {
            throw new IllegalArgumentException("La région spécifiée n'existe pas.");
        }

        zone.setRegion(regionOpt.get());
        zone.setName(zone.getName().trim()); // on garde la version propre
        return zoneRepository.save(zone);
    }

    @Override
    public List<Zone> findByRegion_IdRegion(Long idRegion) {
        return zoneRepository.findByRegion_IdRegion(idRegion);}

}