package tn.ooredoo.gestionforfait.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionforfait.dto.forfaitDTO;
import tn.ooredoo.gestionforfait.model.Forfait;

@Repository
public interface ForfaitRepository extends JpaRepository<Forfait, Long> {

}
