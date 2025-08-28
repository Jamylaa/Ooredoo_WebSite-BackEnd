package tn.ooredoo.gestionuser.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tn.ooredoo.gestionuser.model.PoS;
import tn.ooredoo.gestionuser.model.Secteur;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.PosRepository;
import tn.ooredoo.gestionuser.repository.SecteurRepository;
import tn.ooredoo.gestionuser.repository.UserRepository;
import tn.ooredoo.gestionuser.service.PoSService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pos")
public class PoSController {

    private final PoSService poSService;
    private final UserRepository userRepository;
    private final PosRepository posRepository;
    private final SecteurRepository secteurRepository;

    public PoSController(PoSService poSService,
                         UserRepository userRepository,
                         PosRepository posRepository, SecteurRepository secteurRepository) {
        this.poSService = poSService;
        this.userRepository = userRepository;
        this.posRepository = posRepository;
        this.secteurRepository = secteurRepository;
    }

    @GetMapping({"", "/", "/GetAllPos"})
    public List<PoS> getAllPoS() {
        return poSService.getAllPoS();}

    // Récupérer les PoS d’un secteur
    // @PreAuthorize("hasRole('ADMIN')")
    //@PreAuthorize("isAuthenticated()")
    @GetMapping("/by-secteur/{name}")
    public List<PoS> getPosBySecteur(@PathVariable String name) {
        return poSService.getPosBySecteurName(name);
    }

    //  Assigner chef PoS
    //@PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{idPoS}/assign-chef/{idUser}")
    public ResponseEntity<?> assignChefPoS(@PathVariable Long idPoS, @PathVariable Long idUser) {
        poSService.assignChefPoS(idPoS, idUser);
        return ResponseEntity.ok("Chef assigned.");
    }

    // Supprimer chef PoS
    //@PreAuthorize("hasAnyRole('ADMIN','CHEF_POS')")
//    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{idPoS}/remove-chef")
    public ResponseEntity<?> removeChefPoS(@PathVariable Long idPoS) {
        poSService.removeChefPoS(idPoS);
        return ResponseEntity.ok("Chef removed.");
    }

    // Récupérer les PoS par chef
   // @PreAuthorize("hasAnyRole('ADMIN','CHEF_POS')")
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/by-chef/{idUser}")
    public ResponseEntity<List<PoS>> getByChef(@PathVariable Long idUser) {
        return ResponseEntity.ok(poSService.getPoSByChef(idUser));
    }

    //  Modifier un PoS
    //@PreAuthorize("hasAnyRole('ADMIN','CHEF_POS')")
  //  @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{idPoS}")
    public ResponseEntity<?> updatePoS(@PathVariable Long idPoS, @RequestBody PoS posUpdate) {
        PoS pos = posRepository.findById(idPoS).orElse(null);
        if (pos == null) {
            return ResponseEntity.status(404).body(Map.of(
                "success", false,
                "error", "NOT_FOUND",
                "message", "PoS non trouvé."));
        }
        pos.setName(posUpdate.getName());
        // Gestion sécurisée du secteur
        if (posUpdate.getSecteur() != null && posUpdate.getSecteur().getIdSecteur() != null) {
            Secteur secteur = secteurRepository.findById(posUpdate.getSecteur().getIdSecteur())
                .orElseThrow(() -> new RuntimeException("Secteur non trouvé"));
            pos.setSecteur(secteur);
        }
        posRepository.save(pos);
        return ResponseEntity.ok(Map.of("success", true, "pos", pos));
    }

    // Supprimer un PoS
   // @PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
    //@PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{idPoS}")
    public ResponseEntity<?> deletePoS(@PathVariable Long idPoS) {
        PoS pos = posRepository.findById(idPoS).orElse(null);
        if (pos == null) {
            return ResponseEntity.status(404).body(Map.of(
                "success", false,
                "error", "NOT_FOUND",
                "message", "Point de vente non trouvé."));
        }
        posRepository.delete(pos);
        return ResponseEntity.ok(Map.of("success", true, "message", "PoS supprimé."));
    }
   // @PreAuthorize("hasAnyRole('ADMIN','CHEF_POS')")
  //  @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/byidsecteur/{idSecteur}")
    public List<PoS> getPosBySecteur_IdSecteur(@PathVariable Long idSecteur) {
        return posRepository.findBySecteurWithFetch(idSecteur);
    }
    //@PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
  //  @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/createPoS")
    public ResponseEntity<?> createPoS(@RequestBody PoS poS) {
        try {
            PoS savedPoS = poSService.createPoS(poS);
            return ResponseEntity.ok(savedPoS);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}