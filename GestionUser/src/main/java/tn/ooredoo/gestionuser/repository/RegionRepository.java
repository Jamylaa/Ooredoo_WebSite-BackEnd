package tn.ooredoo.gestionuser.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionuser.model.PoS;
import tn.ooredoo.gestionuser.model.Region;
import tn.ooredoo.gestionuser.model.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {
    boolean existsByChefRegion(User chefRegion);
      Optional<Region> findByName(String name);
    List<Region> findByChefRegion(User chefRegion);
}
