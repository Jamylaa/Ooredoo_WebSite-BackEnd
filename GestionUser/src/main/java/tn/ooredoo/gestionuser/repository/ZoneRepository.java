package tn.ooredoo.gestionuser.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.model.Zone;

import java.util.List;

@Repository
public interface ZoneRepository extends JpaRepository<Zone, Long> {
    boolean existsByChefZone(User chefZone);
    List<Zone> findByChefZone(User chefZone);
    List<Zone> findByRegionName(String name);
  //  List<Zone> findZonesByName(String name);
   // List<Zone> findByName(String name);
    //List<Zone> findByName(String name);
    boolean existsByName(String name);
    @Query("SELECT COUNT(z) > 0 FROM Zone z WHERE LOWER(TRIM(z.name)) = :name")
    boolean existsByNameIgnoreCaseTrimmed(@Param("name") String name);
    List<Zone> findByRegion_IdRegion(Long idRegion);
}