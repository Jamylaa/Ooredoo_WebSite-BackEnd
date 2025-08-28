package tn.ooredoo.gestionformulaire.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.ooredoo.gestionformulaire.models.BandeCommande;

@Repository
public interface BandeCommandeRepository  extends JpaRepository<BandeCommande, Long> {
}
