package tn.ooredoo.gestionuser.service;
import tn.ooredoo.gestionuser.model.PoS;

import java.util.List;

public interface PoSService {

    PoS createPoS(PoS poS);
    List<PoS> getAllPoS();
    List<PoS> getPosBySecteurName(String name);
    List<PoS> getPoSByChef(Long idUser);
    List<PoS> getPosBySecteur_IdSecteur(Long idSecteur) ;

    // List<PoS> getPosBySecteurName(String name);
    void assignChefPoS(Long idPoS, Long idUser);
    void removeChefPoS(Long idPoS);
     }
