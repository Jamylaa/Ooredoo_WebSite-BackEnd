package tn.ooredoo.gestionuser.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionuser.model.Secteur;
import tn.ooredoo.gestionuser.model.User;

import java.util.List;

@Repository
public interface SecteurRepository extends JpaRepository<Secteur, Long> {
    boolean existsByChefSecteur(User chefSecteur);
    boolean existsByName(String name);

    //List<Secteur> findByZone_IdZone(Long idZone);
    // List<Secteur> getSecteurByName(String name);

    @Query("SELECT s FROM Secteur s JOIN FETCH s.zone z JOIN FETCH z.region WHERE z.idZone = :idZone")
    List<Secteur> findByZone_IdZone(@Param("idZone") Long idZone);
    List<Secteur> findByChefSecteur(User chefSecteur);
    List<Secteur> findByZoneName(String name);

    @Query("SELECT s FROM Secteur s JOIN FETCH s.zone WHERE s.zone.idZone = :idZone")
    List<Secteur> findByZoneWithFetch(@Param("idZone") Long idZone);
}