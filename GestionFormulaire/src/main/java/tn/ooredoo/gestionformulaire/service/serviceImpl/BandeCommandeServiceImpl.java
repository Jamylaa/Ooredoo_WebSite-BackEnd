package tn.ooredoo.gestionformulaire.service.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.ooredoo.gestionformulaire.dto.BandeCommandeDTO;
import tn.ooredoo.gestionformulaire.models.BandeCommande;
import tn.ooredoo.gestionformulaire.models.Formulaire;
import tn.ooredoo.gestionformulaire.repositories.BandeCommandeRepository;
import tn.ooredoo.gestionformulaire.repositories.FormulaireRepository;
import tn.ooredoo.gestionformulaire.service.BandeCommandeService;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
public class BandeCommandeServiceImpl implements BandeCommandeService {
    @Autowired
    private BandeCommandeRepository bandeCommandeRepository;
    @Autowired
    private FormulaireRepository formulaireRepository;

    public BandeCommande createBande(BandeCommandeDTO dto) {
        BandeCommande bc = new BandeCommande();
        bc.setLibelle(dto.getLibelle());
        bc.setQuantite(dto.getQuantite());
        bc.setTypeProduit(dto.getTypeProduit());
        bc.setPrixUnitaire(dto.getPrixUnitaire());

        Set<Formulaire> forms = dto.getFormulaireIds().stream()
                .map(id -> formulaireRepository.findById(id).orElseThrow())
                .collect(Collectors.toSet());
        bc.setFormulaires(forms);
        return bandeCommandeRepository.save(bc);
    }

    public List<BandeCommande> getAllBandes() {
        return bandeCommandeRepository.findAll();
    }

    @Override
     public BandeCommande updateBande(Long idBC, BandeCommandeDTO dto) {
        BandeCommande bc = bandeCommandeRepository.findById(idBC).orElseThrow();
        bc.setLibelle(dto.getLibelle());
        bc.setQuantite(dto.getQuantite());
        bc.setTypeProduit(dto.getTypeProduit());
        bc.setPrixUnitaire(dto.getPrixUnitaire());

        Set<Formulaire> forms = dto.getFormulaireIds().stream()
                .map(fid -> formulaireRepository.findById(fid).orElseThrow())
                .collect(Collectors.toSet());
        bc.setFormulaires(forms);
        return bandeCommandeRepository.save(bc);
    }
    @Override
    public void deleteBande(Long idBC) {bandeCommandeRepository.deleteById(idBC);}


}