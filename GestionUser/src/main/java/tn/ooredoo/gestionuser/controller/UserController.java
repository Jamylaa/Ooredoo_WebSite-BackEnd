package tn.ooredoo.gestionuser.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import tn.ooredoo.gestionuser.dto.UserDTO;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import tn.ooredoo.gestionuser.repository.RoleRepository;
import tn.ooredoo.gestionuser.model.Role;
import tn.ooredoo.gestionuser.service.impl.EmailService;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final RoleRepository roleRepository;
    private final EmailService emailService;

    @Autowired
    public UserController(UserService userService,
                          RoleRepository roleRepository,
                          EmailService emailService) {
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.emailService = emailService;
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> userDTOS = userService.getAllUsers();
        return ResponseEntity.ok(userDTOS);}

    @GetMapping("/getbyID/{idUser}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long idUser) {
        return ResponseEntity.ok(userService.getUserById(idUser));}
    
    @PostMapping("/createUser")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDTO) {
        return new ResponseEntity<>(userService.createUser(userDTO), HttpStatus.CREATED);
    }
    
    @PutMapping("/updateUser/{idUser}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long idUser, @Valid @RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(userService.updateUser(idUser, userDTO));
    }
    
    @DeleteMapping("/deleteUser/{idUser}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long idUser) {
        userService.deleteUser(idUser);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<UserDTO> findUserByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.findUserByEmail(email));
    }
    
    @GetMapping("/searchUSerByname/{username}")
    public ResponseEntity<List<UserDTO>> findUsersByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.findUsersByUsername(username));
    }
    
    @GetMapping("/searchAdmin")
    public ResponseEntity<List<UserDTO>> findAdminUsers(@RequestParam Boolean isAdmin) {
        return ResponseEntity.ok(userService.findUsersByIsAdmin(isAdmin));
    }

    @GetMapping("/search/partner")
    public ResponseEntity<List<UserDTO>> findPartnerUsers(@RequestParam Boolean isPartner) {
        return ResponseEntity.ok(userService.findUsersByIsPartner(isPartner));
    }
    
    @GetMapping("/findbycin/{cin}")
    public ResponseEntity<UserDTO> findUserByCin(@PathVariable Integer cin) {
        return ResponseEntity.ok(userService.findUserByCin(cin));
    }

    @GetMapping("/role/{name}")
    public ResponseEntity<List<UserDTO>> findUsersByRole(@PathVariable String name) {
        return ResponseEntity.ok(userService.findUsersByRoleName(name));
    }

    @GetMapping("/roles")
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleRepository.findAll());
    }

    @PostMapping("/send-credentials")
    public ResponseEntity<?> sendCredentials(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String username = payload.get("username"); // à envoyer depuis le frontend ou à récupérer en base
        String password = payload.get("password"); // à envoyer depuis le frontend (si tu veux l’envoyer)
        String subject = "Vos identifiants";
        String text = "Bonjour " + username + ",\n\nVoici vos identifiants :\n" +
                      "Nom d'utilisateur : " + username + "\n" +
                      "Mot de passe : " + password + "\n\n" +
                      "Merci de changer votre mot de passe après connexion.";
        try {
            emailService.sendSimpleEmail(email, subject, text);
            return ResponseEntity.ok(Map.of("success", true, "message", "Email envoyé !"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("success", false, "message", "Erreur lors de l'envoi de l'email."));
        }
    }

    // Block user (admin only)
    @PutMapping("/block/{idUser}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDTO> blockUser(@PathVariable Long idUser) {
        return ResponseEntity.ok(userService.blockUser(idUser));
    }

    // Unblock user (admin only)
    @PutMapping("/unblock/{idUser}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDTO> unblockUser(@PathVariable Long idUser) {
        return ResponseEntity.ok(userService.unblockUser(idUser));}

}