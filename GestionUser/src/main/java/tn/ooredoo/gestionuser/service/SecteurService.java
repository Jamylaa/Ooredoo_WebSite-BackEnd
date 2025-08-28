package tn.ooredoo.gestionuser.service;

import tn.ooredoo.gestionuser.model.Secteur;

import java.util.List;

public interface SecteurService {
    void assignChefSecteur(Long idSecteur, Long idUSer);
    void removeChefSecteur(Long idSecteur);

    List<Secteur> getSecteursByChef(Long idUSer);
    List<Secteur> getSecteursByZoneName(String name);
    List<Secteur> getSecteursByZone_IdZone(Long idZone) ;

    Secteur createSecteur(Secteur secteur);
}