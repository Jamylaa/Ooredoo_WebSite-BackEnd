package tn.ooredoo.gestionuser.service.impl;

import org.springframework.stereotype.Service;
import tn.ooredoo.gestionuser.model.PoS;
import tn.ooredoo.gestionuser.model.Secteur;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.*;
import tn.ooredoo.gestionuser.service.PoSService;
import java.util.List;
import java.util.Optional;

@Service
public class PosServiceImpl implements PoSService {

    private final RegionRepository regionRepository;
    private final UserRepository userRepository;
    private final PosRepository posRepository;
    private final SecteurRepository secteurRepository;
    private final ZoneRepository zoneRepository;

    public PosServiceImpl(RegionRepository regionRepository,
                          SecteurRepository secteurRepository,
                          PosRepository posRepository,
                          ZoneRepository zoneRepository,
                          UserRepository userRepository) {
        this.regionRepository = regionRepository;
        this.userRepository = userRepository;
        this.zoneRepository = zoneRepository;
        this.posRepository = posRepository;
        this.secteurRepository = secteurRepository; }

    @Override
    public List<PoS> getAllPoS() {return posRepository.findAll();}

    @Override
    public PoS createPoS(PoS poS) {
        PoS pos = new PoS();
        pos.setName(poS.getName());

        Optional<Secteur> secteur = secteurRepository.findById(poS.getSecteur().getIdSecteur());
        secteur.ifPresent(pos::setSecteur);
        Optional<User> chefPoS = poS.getChefPoS() != null
                ? userRepository.findById(poS.getChefPoS().getIdUser())
                : Optional.empty();
        chefPoS.ifPresent(pos::setChefPoS);
        return posRepository.save(pos);}

    @Override
    public List<PoS> getPosBySecteur_IdSecteur(Long idSecteur) {
        return posRepository.findBySecteur_IdSecteur(idSecteur);}

    @Override
    public List<PoS> getPosBySecteurName(String name) {
        return posRepository.findBySecteurName(name);}

    @Override
    public void assignChefPoS(Long idPoS, Long idUSer) {
        PoS pos = posRepository.findById(idPoS)
                .orElseThrow(() -> new RuntimeException("POS not found"));

        User user = userRepository.findById(idUSer)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isChef = regionRepository.existsByChefRegion(user)
                || zoneRepository.existsByChefZone(user)
                || secteurRepository.existsByChefSecteur(user)
                || posRepository.existsByChefPoS(user);

        if (isChef) throw new IllegalStateException("User is already assigned as a chef.");
        pos.setChefPoS(user);
        posRepository.save(pos); }

    @Override
    public void removeChefPoS(Long idPoS) {
        PoS pos = posRepository.findById(idPoS)
                .orElseThrow(() -> new RuntimeException("POS not found"));
        pos.setChefPoS(null);
        posRepository.save(pos);}

    @Override
    public List<PoS> getPoSByChef(Long idUser) {
        User user = userRepository.findById(idUser).orElseThrow();
        return posRepository.findByChefPoS(user);}

}