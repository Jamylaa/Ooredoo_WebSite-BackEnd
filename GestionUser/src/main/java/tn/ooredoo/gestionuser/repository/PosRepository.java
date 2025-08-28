package tn.ooredoo.gestionuser.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionuser.model.PoS;
import tn.ooredoo.gestionuser.model.User;
import java.util.List;

@Repository
public interface PosRepository extends JpaRepository<PoS, Long> {
    boolean existsByChefPoS(User chefPoS);

    // List<PoS> getByName(String name);
   // List<PoS> findBySecteurName(String name);

    @Query("SELECT p FROM PoS p WHERE p.secteur.name = :name")
    List<PoS> findBySecteurName(@Param("name") String name);
    @Query("SELECT p FROM PoS p JOIN FETCH p.secteur WHERE p.secteur.idSecteur = :idSecteur")
    List<PoS> findBySecteurWithFetch(@Param("idSecteur") Long idSecteur);
    List<PoS> findBySecteur_IdSecteur(Long idSecteur);
    List<PoS> findByChefPoS(User chefPoS);

}