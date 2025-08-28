package tn.ooredoo.gestionformulaire.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionformulaire.models.Formulaire;
@Repository
public interface FormulaireRepository extends JpaRepository<Formulaire, Long> {
}
