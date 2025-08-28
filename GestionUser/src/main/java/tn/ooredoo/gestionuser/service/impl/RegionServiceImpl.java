package tn.ooredoo.gestionuser.service.impl;
import org.springframework.stereotype.Service;
import tn.ooredoo.gestionuser.model.Region;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.*;
import tn.ooredoo.gestionuser.service.RegionService;
import tn.ooredoo.gestionuser.service.UserService;
import java.util.List;

@Service
public class RegionServiceImpl implements RegionService {

    private final RegionRepository regionRepository;
    private final UserRepository userRepository;
    private final PosRepository posRepository;
    private final SecteurRepository secteurRepository;
    private final ZoneRepository zoneRepository;

    public RegionServiceImpl(RegionRepository regionRepository,
                             SecteurRepository secteurRepository,
                             PosRepository posRepository,
                             ZoneRepository zoneRepository,
                             UserRepository userRepository) {
        this.regionRepository = regionRepository;
        this.userRepository = userRepository;
        this.zoneRepository = zoneRepository;
        this.posRepository = posRepository;
        this.secteurRepository = secteurRepository;
    }

    @Override
    public void assignChefRegion(Long idRegion, Long idUser) {
        Region region = regionRepository.findById(idRegion)
                .orElseThrow(() -> new RuntimeException("Region not found"));

        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isChef = regionRepository.existsByChefRegion(user)
                || zoneRepository.existsByChefZone(user)
                || secteurRepository.existsByChefSecteur(user)
                || posRepository.existsByChefPoS(user);

        if (isChef) throw new IllegalStateException("Cet utilisateur est déjà chef d'une autre entité. Veuillez choisir un autre utilisateur.");

        region.setChefRegion(user);
        regionRepository.save(region); }
    @Override
    public void removeChefRegion(Long idRegion) {
        Region region = regionRepository.findById(idRegion)
                .orElseThrow(() -> new RuntimeException("Region not found"));
        region.setChefRegion(null);
        regionRepository.save(region); }

    @Override
    public List<Region> getRegionsByChef(Long idUser) {
        User user = userRepository.findById(idUser).orElseThrow();
        return regionRepository.findByChefRegion(user); }

    @Override
    public List<Region> getAllRegions() {return regionRepository.findAll();}

    @Override
    public Region createRegion(Region region) {return regionRepository.save(region);}
}