package tn.ooredoo.gestionuser.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.ooredoo.gestionuser.model.Secteur;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.SecteurRepository;
import tn.ooredoo.gestionuser.repository.UserRepository;
import tn.ooredoo.gestionuser.service.SecteurService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/secteurs")
public class SecteurController {

    private final SecteurService secteurService;
    private final UserRepository userRepository;
    private final SecteurRepository secteurRepository;

    public SecteurController(SecteurService secteurService,
                             UserRepository userRepository,
                             SecteurRepository secteurRepository) {
        this.secteurService = secteurService;
        this.userRepository = userRepository;
        this.secteurRepository = secteurRepository; }

    @GetMapping("/by-id-zone/{idZone}")
    public List<Secteur> getSecteursByZone_IdZone(@PathVariable Long idZone) {
        return secteurRepository.findByZoneWithFetch(idZone);}
    // Récupérer les secteurs d'une zone
    @GetMapping("/by-zone/{name}")
    public List<Secteur> getSecteursByZone(@PathVariable String name) {
        return secteurService.getSecteursByZoneName(name); }

    //getAllSecteurs
    @GetMapping("/secteurs")
    public List<Secteur> getAllSecteurs(){return secteurRepository.findAll();}

    //  Assigner un chef à un secteur
    @PostMapping("/{idSecteur}/assign-chef/{idUser}")
    public ResponseEntity<?> assignChefSecteur(@PathVariable Long idSecteur, @PathVariable Long idUser) {
        secteurService.assignChefSecteur(idSecteur, idUser);
        return ResponseEntity.ok("Chef assigned."); }

    //  Supprimer le chef d'un secteur
    @DeleteMapping("/{idSecteur}/remove-chef")
    public ResponseEntity<?> removeChefSecteur(@PathVariable Long idSecteur) {
        secteurService.removeChefSecteur(idSecteur);
        return ResponseEntity.ok("Chef removed."); }

    //  Récupérer les secteurs d’un chef
    @GetMapping("/by-chef/{idUser}")
    public ResponseEntity<List<Secteur>> getByChef(@PathVariable Long idUser) {
        return ResponseEntity.ok(secteurService.getSecteursByChef(idUser)); }

    //  Modifier un secteur
    @PutMapping("/{idSecteur}")
    public ResponseEntity<?> updateSecteur(@PathVariable Long idSecteur, @RequestBody Secteur secteurUpdate) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "UNAUTHORIZED",
                    "message", "Utilisateur non authentifié."));
        }

        Secteur secteur = secteurRepository.findById(idSecteur).orElse(null);
        if (secteur == null) {
            return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "error", "NOT_FOUND",
                    "message", "Secteur non trouvé."));
        }

        boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());
        boolean isChef = secteur.getChefSecteur() != null &&
                secteur.getChefSecteur().getIdUser().equals(user.getIdUser());

        if (!isAdmin && !isChef) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "FORBIDDEN",
                    "message", "Vous n'avez pas le droit de modifier ce secteur."));
        }

        secteur.setName(secteurUpdate.getName());
        secteurRepository.save(secteur);

        return ResponseEntity.ok(Map.of("success", true, "secteur", secteur));
    }

    // Supprimer un secteur
    @DeleteMapping("/{idSecteur}")
    public ResponseEntity<?> deleteSecteur(@PathVariable Long idSecteur) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "UNAUTHORIZED",
                    "message", "Utilisateur non authentifié."));
        }

        Secteur secteur = secteurRepository.findById(idSecteur).orElse(null);
        if (secteur == null) {
            return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "error", "NOT_FOUND",
                    "message", "Secteur non trouvé."));
        }

        boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());
        boolean isChef = secteur.getChefSecteur() != null &&
                secteur.getChefSecteur().getIdUser().equals(user.getIdUser());

        if (!isAdmin && !isChef) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "FORBIDDEN",
                    "message", "Vous n'avez pas le droit de supprimer ce secteur."));
        }

        secteurRepository.delete(secteur);

        return ResponseEntity.ok(Map.of("success", true, "message", "Secteur supprimé."));
    }

    @PostMapping("/createSecteur")
    public ResponseEntity<?> createSecteur(@RequestBody Secteur secteur) {
        try {
            Secteur savedSecteur = secteurService.createSecteur(secteur);
            return ResponseEntity.ok(savedSecteur);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}