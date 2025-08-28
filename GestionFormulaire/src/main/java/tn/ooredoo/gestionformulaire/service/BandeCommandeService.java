package tn.ooredoo.gestionformulaire.service;

import tn.ooredoo.gestionformulaire.dto.BandeCommandeDTO;
import tn.ooredoo.gestionformulaire.models.BandeCommande;

import java.util.List;

public interface BandeCommandeService {
    BandeCommande createBande(BandeCommandeDTO dto);
    List<BandeCommande> getAllBandes();
    BandeCommande updateBande(Long idBC, BandeCommandeDTO dto);
    void deleteBande(Long idBC);
}
