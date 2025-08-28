package tn.ooredoo.gestionformulaire.service.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import tn.ooredoo.gestionformulaire.dto.FormulaireDTO;
import tn.ooredoo.gestionformulaire.models.Field;
import tn.ooredoo.gestionformulaire.models.Formulaire;
import tn.ooredoo.gestionformulaire.repositories.FieldRepository;
import tn.ooredoo.gestionformulaire.repositories.FormulaireRepository;
import tn.ooredoo.gestionformulaire.service.FormulaireService;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FormulaireServiceImpl implements FormulaireService {
    @Autowired
    private FormulaireRepository formulaireRepository;
    @Autowired
    private FieldRepository fieldRepository;

    //with dto
    @Override
    public Formulaire createFormulaire(FormulaireDTO dto) {
        Formulaire form = new Formulaire();
        form.setTitle(dto.getTitle());
        Set<Field> fields = dto.getFieldIds().stream()
                .map(id -> fieldRepository.findById(id).orElseThrow())
                .collect(Collectors.toSet());
        form.setFields(fields);
        return formulaireRepository.save(form); }
    @Override
    public List<Formulaire> getAllFormulaires() {return formulaireRepository.findAll();}

    @Override
    public Formulaire updateFormulaire(Long idFormulaire, FormulaireDTO dto) {
        Formulaire form = formulaireRepository.findById(idFormulaire).orElseThrow();
        form.setTitle(dto.getTitle());
        Set<Field> fields = dto.getFieldIds().stream()
                .map(fid -> fieldRepository.findById(fid).orElseThrow())
                .collect(Collectors.toSet());
        form.setFields(fields);
        return formulaireRepository.save(form); }
    @Override
    public void deleteFormulaire(Long idFormulaire) {
        formulaireRepository.deleteById(idFormulaire); }
}