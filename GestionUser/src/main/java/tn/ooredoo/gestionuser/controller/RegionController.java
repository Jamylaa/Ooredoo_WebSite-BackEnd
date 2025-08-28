package tn.ooredoo.gestionuser.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import tn.ooredoo.gestionuser.model.Region;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.*;
import tn.ooredoo.gestionuser.service.RegionService;
import tn.ooredoo.gestionuser.service.UserService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/regions")
public class RegionController {

    private final RegionService regionService;
    private final ZoneRepository zoneRepository;
    private final SecteurRepository secteurRepository;
    private final PosRepository posRepository;
    private final RoleRepository roleRepository;
    private final UserService userService;
    private final UserRepository userRepository;
    private final RegionRepository regionRepository;

    public RegionController(RegionService regionService,
                            ZoneRepository zoneRepository,
                            SecteurRepository secteurRepository,
                            PosRepository posRepository,
                            RoleRepository roleRepository,
                            UserService userService,
                            UserRepository userRepository,
                            RegionRepository regionRepository) {
        this.regionService = regionService;
        this.zoneRepository = zoneRepository;
        this.secteurRepository = secteurRepository;
        this.posRepository = posRepository;
        this.roleRepository = roleRepository;
        this.userService = userService;
        this.userRepository = userRepository;
        this.regionRepository = regionRepository;
    }

    // Liste des régions
    //@PreAuthorize("isAuthenticated()")
    @GetMapping("getAllRegions")
    public List<Region> getAllRegions() {
        return regionService.getAllRegions();
    }

    //  Affecter un chef à une région
   // @PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
    @PostMapping("/{idRegion}/assignChef/{idUser}")
    public ResponseEntity<?> assignChefRegion(@PathVariable Long idRegion, @PathVariable Long idUser) {
        regionService.assignChefRegion(idRegion, idUser);
        return ResponseEntity.ok("Chef assigned.");}

    //  Supprimer le chef d'une région
  //  @PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
    @DeleteMapping("/{idRegion}/removeChef")
    public ResponseEntity<?> removeChefRegion(@PathVariable Long idRegion) {
        regionService.removeChefRegion(idRegion);
        return ResponseEntity.ok("Chef removed.");}

    //  Récupérer les régions gérées par un chef
    @GetMapping("/GetBychef/{idUser}")
  //  @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Region>> getByChef(@PathVariable Long idUser) {
        return ResponseEntity.ok(regionService.getRegionsByChef(idUser));}

    //  Modifier une région
    @PutMapping("/{idRegion}")
  //  @PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
    public ResponseEntity<?> updateRegion(@PathVariable Long idRegion, @RequestBody Region regionUpdate) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "UNAUTHORIZED",
                    "message", "Utilisateur non authentifié."));
        }

        Region region = regionRepository.findById(idRegion).orElse(null);
        if (region == null) {
            return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "error", "NOT_FOUND",
                    "message", "Région non trouvée."));
        }

        boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());
        boolean isChef = region.getChefRegion() != null && region.getChefRegion().getIdUser().equals(user.getIdUser());

        if (!isAdmin && !isChef) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "FORBIDDEN",
                    "message", "Vous n'avez pas le droit de modifier cette région."));
        }

        region.setName(regionUpdate.getName());
        regionRepository.save(region);

        return ResponseEntity.ok(Map.of("success", true, "region", region));
    }

    //  Supprimer une région
    @DeleteMapping("/{idRegion}")
  //  @PreAuthorize("hasRole('ADMIN')")
    //@PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
    public ResponseEntity<?> deleteRegion(@PathVariable Long idRegion) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "UNAUTHORIZED",
                    "message", "Utilisateur non authentifié."));
        }

        Region region = regionRepository.findById(idRegion).orElse(null);
        if (region == null) {
            return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "error", "NOT_FOUND",
                    "message", "Région non trouvée."));
        }

        boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());
        boolean isChef = region.getChefRegion() != null && region.getChefRegion().getIdUser().equals(user.getIdUser());

        if (!isAdmin && !isChef) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "FORBIDDEN",
                    "message", "Vous n'avez pas le droit de supprimer cette région."));
        }

        regionRepository.delete(region);
        return ResponseEntity.ok(Map.of("success", true, "message", "Région supprimée.")); }

    //@PreAuthorize("hasAnyRole('ADMIN','CHEF_REGION')")
  //  @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/createRegion")
    public ResponseEntity<?> createRegion(@RequestBody Region region) {
        if (region.getName() == null || region.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Le nom de la région est obligatoire."));
        }
        if (regionRepository.findByName(region.getName()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Une région avec ce nom existe déjà."));
        }
        Region savedRegion = regionRepository.save(region);
        return ResponseEntity.ok(Map.of("success", true, "region", savedRegion));
    }
}