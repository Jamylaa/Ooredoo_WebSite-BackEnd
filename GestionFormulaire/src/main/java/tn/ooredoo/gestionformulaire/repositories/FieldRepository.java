package tn.ooredoo.gestionformulaire.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionformulaire.models.Field;

@Repository
public interface FieldRepository extends JpaRepository<Field, Long> {
}
