package tn.ooredoo.gestionuser.service.impl;

import org.springframework.stereotype.Service;
import tn.ooredoo.gestionuser.model.Secteur;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.*;
import tn.ooredoo.gestionuser.service.SecteurService;

import java.util.List;
@Service
public class SecteurServiceImpl implements SecteurService {
    private final RegionRepository regionRepository;
    private final UserRepository userRepository;
    private final PosRepository posRepository;
    private final SecteurRepository secteurRepository;
    private final ZoneRepository zoneRepository;

    public SecteurServiceImpl(RegionRepository regionRepository,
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
    public void assignChefSecteur(Long idSecteur, Long idUser) {
        Secteur secteur = secteurRepository.findById(idSecteur)
                .orElseThrow(() -> new RuntimeException("Secteur not found"));

        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isChef = regionRepository.existsByChefRegion(user)
                || zoneRepository.existsByChefZone(user)
                || secteurRepository.existsByChefSecteur(user)
                || posRepository.existsByChefPoS(user);

        if (isChef)
            throw new IllegalStateException("Cet utilisateur est déjà chef d'une autre entité. Veuillez choisir un autre utilisateur.");

        secteur.setChefSecteur(user);
        secteurRepository.save(secteur);
    }

    @Override
    public void removeChefSecteur(Long idSecteur) {
        Secteur secteur = secteurRepository.findById(idSecteur)
                .orElseThrow(() -> new RuntimeException("Secteur not found"));
        secteur.setChefSecteur(null);
        secteurRepository.save(secteur);
    }

    @Override
    public List<Secteur> getSecteursByChef(Long idUser) {
        User user = userRepository.findById(idUser).orElseThrow();
        return secteurRepository.findByChefSecteur(user);
    }

    @Override
    public List<Secteur> getSecteursByZoneName(String name) {
        return secteurRepository.findByZoneName(name);
    }

    @Override
    public Secteur createSecteur(Secteur secteur) {
        // Vérifier unicité du nom
        if (secteurRepository.existsByName(secteur.getName())) {
            throw new IllegalArgumentException("Un secteur avec ce nom existe déjà.");
        }
        // Vérifier que la zone existe
        if (secteur.getZone() == null || secteur.getZone().getIdZone() == null) {
            throw new IllegalArgumentException("La zone doit être spécifiée.");
        }
        var zoneOpt = zoneRepository.findById(secteur.getZone().getIdZone());
        if (zoneOpt.isEmpty()) {
            throw new IllegalArgumentException("La zone spécifiée n'existe pas.");
        }
        secteur.setZone(zoneOpt.get());
        return secteurRepository.save(secteur);
    }

    @Override
    public List<Secteur> getSecteursByZone_IdZone(Long idZone) {
        return secteurRepository.findByZone_IdZone(idZone);}
}