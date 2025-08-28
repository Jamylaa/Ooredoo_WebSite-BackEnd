package tn.ooredoo.gestionformulaire.service;

import tn.ooredoo.gestionformulaire.dto.FormulaireDTO;
import tn.ooredoo.gestionformulaire.models.Formulaire;
import java.util.List;

public interface FormulaireService {
    Formulaire createFormulaire(FormulaireDTO dto);
    List<Formulaire> getAllFormulaires();
    Formulaire updateFormulaire(Long idFormulaire, FormulaireDTO dto);
    void deleteFormulaire(Long idFormulaire);
}
