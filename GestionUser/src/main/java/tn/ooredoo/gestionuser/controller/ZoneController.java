package tn.ooredoo.gestionuser.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.ooredoo.gestionuser.model.Zone;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.UserRepository;
import tn.ooredoo.gestionuser.repository.ZoneRepository;
import tn.ooredoo.gestionuser.service.ZoneService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import java.util.Map;
import tn.ooredoo.gestionuser.model.Region;
import tn.ooredoo.gestionuser.repository.RegionRepository;

@RestController
@RequestMapping("/api/zones")
public class ZoneController {

    private final ZoneService zoneService;
    private final UserRepository userRepository;
    private final ZoneRepository zoneRepository;
    private final RegionRepository regionRepository;

    public ZoneController(ZoneService zoneService,
                          UserRepository userRepository,
                          ZoneRepository zoneRepository,
                          RegionRepository regionRepository) {
        this.zoneService = zoneService;
        this.userRepository = userRepository;
        this.zoneRepository = zoneRepository;
        this.regionRepository = regionRepository;
    }

    //  Récupérer les zones d'une région
    @GetMapping("/getzoneby-region/{name}")
    public List<Zone> getZonesByRegion(@PathVariable String name) {
        return zoneService.getZonesByRegionName(name);}

    //  Assigner chef zone
    @PostMapping("/{idZone}/assign-chef/{idUser}")
    public ResponseEntity<?> assignChefZone(@PathVariable Long idZone, @PathVariable Long idUser) {
        zoneService.assignChefZone(idZone, idUser);
        return ResponseEntity.ok("Chef assigned successfully.");}

    //  Supprimer chef zone
    @DeleteMapping("/{idZone}/remove-chef")
    public ResponseEntity<?> removeChefZone(@PathVariable Long idZone) {
        zoneService.removeChefZone(idZone);
        return ResponseEntity.ok("Chef removed successfully.");}

    //  Récupérer les zones par chef
    @GetMapping("/by-chef/{idUser}")
    public ResponseEntity<List<Zone>> getZonesByChef(@PathVariable Long idUser) {
        return ResponseEntity.ok(zoneService.getZonesByChef(idUser));}

    //  Modifier une zone
    @PutMapping("/updateZone/{idZone}")
    public ResponseEntity<?> updateZone(@PathVariable Long idZone, @RequestBody Zone zoneUpdate) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "UNAUTHORIZED",
                    "message", "Utilisateur non authentifié."));}

        Zone zone = zoneRepository.findById(idZone).orElse(null);
        if (zone == null) {
            return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "error", "NOT_FOUND",
                    "message", "Zone non trouvée."));}

        boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());
        boolean isChef = zone.getChefZone() != null &&
                zone.getChefZone().getIdUser().equals(user.getIdUser());

        if (!isAdmin && !isChef) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "FORBIDDEN",
                    "message", "Vous n'avez pas le droit de modifier cette zone."));}

        zone.setName(zoneUpdate.getName());
        zoneRepository.save(zone);

        return ResponseEntity.ok(Map.of("success", true, "zone", zone));}

    // Supprimer une zone
    @DeleteMapping("/{idZone}")
    public ResponseEntity<?> deleteZone(@PathVariable Long idZone) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "UNAUTHORIZED",
                    "message", "Utilisateur non authentifié."));}

        Zone zone = zoneRepository.findById(idZone).orElse(null);
        if (zone == null) {
            return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "error", "NOT_FOUND",
                    "message", "Zone non trouvée."));}

        boolean isAdmin = user.getRole() != null && "ADMIN".equals(user.getRole().getName());
        boolean isChef = zone.getChefZone() != null &&
                zone.getChefZone().getIdUser().equals(user.getIdUser());

        if (!isAdmin && !isChef) {
            return ResponseEntity.status(403).body(Map.of(
                    "success", false,
                    "error", "FORBIDDEN",
                    "message", "Vous n'avez pas le droit de supprimer cette zone."));}

        zoneRepository.delete(zone);
        return ResponseEntity.ok(Map.of("success", true, "message", "Zone supprimée."));
    }
    @PostMapping("/createZone")
    public ResponseEntity<Zone> createZone(@RequestBody Map<String, Object> payload) {
        String zoneName = (String) payload.get("name");
        Map<String, Object> regionMap = (Map<String, Object>) payload.get("region");
        if (regionMap == null || regionMap.get("idRegion") == null) {
            return ResponseEntity.badRequest().build();
        }
        Long idRegion = ((Number) regionMap.get("idRegion")).longValue();
        Region region = regionRepository.findById(idRegion)
                .orElseThrow(() -> new RuntimeException("Région inconnue"));
        Zone zone = new Zone();
        zone.setName(zoneName);
        zone.setRegion(region);
        Zone savedZone = zoneRepository.save(zone);
        return ResponseEntity.ok(savedZone); // <-- retourne l'objet Zone créé
    }
    @GetMapping("/by-region-id/{idRegion}")
    public List<Zone> getZonesByIdRegion(@PathVariable Long idRegion) {
        return zoneService.findByRegion_IdRegion(idRegion);}

    @GetMapping("/zones")
    public ResponseEntity<List<Zone>> getAllZones() {
        List<Zone> zones = zoneRepository.findAll();
        return ResponseEntity.ok(zones); }
}