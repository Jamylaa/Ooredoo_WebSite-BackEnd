package tn.ooredoo.gestionformulaire.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.ooredoo.gestionformulaire.dto.BandeCommandeDTO;
import tn.ooredoo.gestionformulaire.dto.FieldDTO;
import tn.ooredoo.gestionformulaire.dto.FormulaireDTO;
import tn.ooredoo.gestionformulaire.models.BandeCommande;
import tn.ooredoo.gestionformulaire.models.Field;
import tn.ooredoo.gestionformulaire.models.Formulaire;
import tn.ooredoo.gestionformulaire.service.BandeCommandeService;
import tn.ooredoo.gestionformulaire.service.FieldService;
import tn.ooredoo.gestionformulaire.service.FormulaireService;
import tn.ooredoo.gestionformulaire.service.EmailService;

import java.util.List;

@RestController
@RequestMapping("/api/formulaires")
@CrossOrigin(origins = "http://localhost:4200",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
 public class FormulaireController {

    @Autowired
    private FieldService fieldService;
    @Autowired
    private FormulaireService formulaireService;
    @Autowired
    private BandeCommandeService bandeCommandeService;
    @Autowired
    private EmailService emailService;

    @PostMapping("/createForm")
    public ResponseEntity<Formulaire> createForm(@RequestBody FormulaireDTO formulaire) {
        return ResponseEntity.ok(formulaireService.createFormulaire(formulaire)); }

    @GetMapping("/getAllForms")
    public ResponseEntity<List<Formulaire>> getAllForms() {
        return ResponseEntity.ok(formulaireService.getAllFormulaires()); }

    @PostMapping("/createField")
    public ResponseEntity<Field> createField(@RequestBody FieldDTO dto) {
        return ResponseEntity.ok(fieldService.createField(dto)); }

    @GetMapping("/getAllFields")
    public List<Field> getAllFields() {return fieldService.getAllFields();}

    @PutMapping("/updateField/{idField}")
    public ResponseEntity<Field> updateField(@PathVariable Long idField, @RequestBody FieldDTO dto) {
        return ResponseEntity.ok(fieldService.updateField(idField, dto));}

    @DeleteMapping("/deleteField/{idField}")
    public ResponseEntity<Void> deleteField(@PathVariable Long idField) {
        fieldService.deleteField(idField);
        return ResponseEntity.noContent().build(); }

    @PutMapping("/updateForm/{idFormulaire}")
    public ResponseEntity<Formulaire> updateForm(@PathVariable Long idFormulaire, @RequestBody FormulaireDTO dto) {
        return ResponseEntity.ok(formulaireService.updateFormulaire(idFormulaire, dto)); }

    @DeleteMapping("/deleteForm/{idFormulaire}")
    public ResponseEntity<Void> deleteForm(@PathVariable Long idFormulaire) {
        formulaireService.deleteFormulaire(idFormulaire);
        return ResponseEntity.noContent().build(); }

    @PostMapping("/createBande")
    public ResponseEntity<BandeCommande> createBande(@RequestBody BandeCommandeDTO dto) {
        BandeCommande bande = bandeCommandeService.createBande(dto);
        emailService.sendBandeCommandeToEmail(bande, dto.getEmail());
        return ResponseEntity.ok(bande);
    }

    @GetMapping("/getAllBandes")
    public List<BandeCommande> getAllBandes() {
        return bandeCommandeService.getAllBandes();}

    @PutMapping("/updateBande/{idBC}")
    public ResponseEntity<BandeCommande> updateBande(@PathVariable Long idBC, @RequestBody BandeCommandeDTO dto) {
        return ResponseEntity.ok(bandeCommandeService.updateBande(idBC, dto)); }

    @DeleteMapping("/deleteBande/{idBC}")
    public ResponseEntity<Void> deleteBande(@PathVariable Long idBC) {
        bandeCommandeService.deleteBande(idBC);
        return ResponseEntity.noContent().build();}

}

//    private FieldService fieldService;
//    @Autowired
//    private FormulaireService formulaireService;
//    @Autowired
//    private BandeCommandeService bandeCommandeService;
//
//    @PostMapping("createForm")
//    public ResponseEntity<Formulaire> createForm(@RequestBody FormulaireDTO formulaire) {
//        return ResponseEntity.ok(formulaireService.createFormulaire(formulaire));
//    }
//
//    @GetMapping("getALlForms")
//    public ResponseEntity<List<Formulaire>> getAllForms() {
//        return ResponseEntity.ok(formulaireService.getAllFormulaires());
//    }
//
//    @PostMapping("/fields")
//    public ResponseEntity<Field> createField(@RequestBody FieldDTO dto) {
//        return ResponseEntity.ok(fieldService.create(dto));
//    }
//
//    @GetMapping("/fields")
//    public List<Field> getAllFields() {
//        return fieldService.getAll();
//    }
//
//    @PostMapping("/bandes")
//    public ResponseEntity<BandeCommande> createBande(@RequestBody BandeCommandeDTO dto) {
//        return ResponseEntity.ok(bandeCommandeService.create(dto));
//    }
//
//    @GetMapping("/bandes")
//    public List<BandeCommande> getAllBandes() {
//        return bandeCommandeService.getAll();
//    }