package tn.ooredoo.gestionforfait.controller;
import org.springframework.web.bind.annotation.*;
import tn.ooredoo.gestionforfait.dto.forfaitDTO;
import tn.ooredoo.gestionforfait.model.Forfait;
import tn.ooredoo.gestionforfait.service.ForfaitService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@RestController
@RequestMapping("/api/forfaits")
@CrossOrigin(origins = "http://localhost:4200")

public class ForfaitController {
    private final ForfaitService service;

    public ForfaitController(ForfaitService service) {
        this.service = service;}

//        private List<forfaitDTO> forfaits = new ArrayList<>(Arrays.asList(
//                new forfaitDTO(1L, "Forfait Mini", "1 Go", "5 DT", "Valable 7 jours"),
//                new forfaitDTO(2L, "Forfait Classique", "5 Go", "15 DT", "Valable 30 jours"),
//                new forfaitDTO(3L, "Forfait Max", "10 Go", "25 DT", "Valable 30 jours"),
//                new forfaitDTO(4L, "Forfait Illimité", "Illimité", "50 DT", "Valable 30 jours")
//        ));

    @GetMapping("/getAll")
    public List<Forfait> getAll() { return service.findAll(); }

     @GetMapping("getOne/{idForfait}")
     public Forfait getOne(@PathVariable Long idForfait) { return service.findById(idForfait); }

    @PostMapping("/createForfait")
    public Forfait create(@RequestBody Forfait f) { return service.save(f); }

    @PutMapping("/updateForfait/{idForfait}")
    public Forfait update(@PathVariable Long idForfait, @RequestBody Forfait f) {
         return service.update(idForfait, f); }

    @DeleteMapping("/deleteForfait/{idForfait}")
    public void delete(@PathVariable Long idForfait) { 
        service.delete(idForfait); }
}