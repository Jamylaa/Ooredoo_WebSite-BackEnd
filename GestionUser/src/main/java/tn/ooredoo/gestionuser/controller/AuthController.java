package tn.ooredoo.gestionuser.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StreamUtils;

import tn.ooredoo.gestionuser.dto.AuthRequest;
import tn.ooredoo.gestionuser.dto.AuthResponse;
import tn.ooredoo.gestionuser.dto.UserDTO;
import tn.ooredoo.gestionuser.model.*;
import tn.ooredoo.gestionuser.repository.*;
import tn.ooredoo.gestionuser.service.impl.EmailService;
import tn.ooredoo.gestionuser.service.impl.UserDetailsServiceImpl;
import tn.ooredoo.gestionuser.utils.JwtUtil;
import tn.ooredoo.gestionuser.service.UserService;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    @Autowired
    private EmailService emailService;

    private final RoleRepository roleRepository;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final RegionRepository regionRepository;
    private final ZoneRepository zoneRepository;
    private final SecteurRepository secteurRepository;
    private final PosRepository posRepository;
    private final UserService userService;

    public AuthController(RoleRepository roleRepository,
                          AuthenticationManager authenticationManager,
                          UserDetailsServiceImpl userDetailsService,
                          UserRepository userRepository,
                          JwtUtil jwtUtil,
                          PasswordEncoder passwordEncoder,
                          RegionRepository regionRepository,
                          ZoneRepository zoneRepository,
                          SecteurRepository secteurRepository,
                          PosRepository posRepository,
                          UserService userService) {
        this.roleRepository = roleRepository;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.regionRepository = regionRepository;
        this.zoneRepository = zoneRepository;
        this.secteurRepository = secteurRepository;
        this.posRepository = posRepository;
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserDTO userDTO) {
        // ... logique de création d’utilisateur
        emailService.sendSimpleEmail(
                userDTO.getEmail(),
                "Bienvenue sur notre plateforme",
                "Bonjour " + userDTO.getUsername() + ",\nVotre compte a bien été créé !"
        );
        return ResponseEntity.ok("Utilisateur créé et email envoyé !");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
            UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
            String token = jwtUtil.generateToken(userDetails.getUsername());
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }
    }

    @PostMapping("/registerJson")
    public ResponseEntity<Map<String, Object>> registerJson(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("email") String email,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @RequestParam("role") String role,
            @RequestParam(value = "isAdmin", defaultValue = "false") Boolean isAdmin,
            @RequestParam(value = "isPartner", defaultValue = "false") Boolean isPartner,
            @RequestParam(value = "cin", required = false) Integer cin,
            @RequestParam(value = "address", required = false) String address,
            @RequestParam(value = "dateOfBirth", required = false) String dateOfBirth,
            @RequestParam(value = "firstname", required = false) String firstname,
            @RequestParam(value = "lastname", required = false) String lastname,
            @RequestParam(value = "idRegion", required = false) Long idRegion,
            @RequestParam(value = "idZone", required = false) Long idZone,
            @RequestParam(value = "idSecteur", required = false) Long idSecteur,
            @RequestParam(value = "companyName", required = false) String companyName,
            @RequestParam(value = "idPos", required = false) Long idPos) throws IOException {

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setIsAdmin(isAdmin);
        user.setIsPartner(isPartner);
        user.setCompanyName(companyName);
        user.setCin(cin);
        user.setAddress(address);
        user.setFirstname(firstname);
        user.setLastname(lastname);
        if (dateOfBirth != null && !dateOfBirth.isEmpty()) {
            user.setDateOfBirth(LocalDate.parse(dateOfBirth));
        }

        if (image != null && !image.isEmpty()) {
            String originalFilename = image.getOriginalFilename();
            String uniqueFilename = UUID.randomUUID().toString() + "_" + originalFilename;
            Path uploadDir = Paths.get("uploads");
            if (!Files.exists(uploadDir)) Files.createDirectories(uploadDir);
            Path filePath = uploadDir.resolve(uniqueFilename);
            Files.write(filePath, image.getBytes());
            user.setImage(uniqueFilename);
        }

        Role userRole = roleRepository.findByName(role.trim())
                .orElseThrow(() -> new IllegalArgumentException("Role '" + role + "' not found"));
        user.setRole(userRole);

        if (idRegion != null)
            user.setRegion(regionRepository.findById(idRegion).orElseThrow());
        if (idZone != null)
            user.setZone(zoneRepository.findById(idZone).orElseThrow());
        if (idSecteur != null)
            user.setSecteur(secteurRepository.findById(idSecteur).orElseThrow());
        if (idPos != null)
            user.setPos(posRepository.findById(idPos).orElseThrow());

        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "idUser", savedUser.getIdUser(),
                "message", "User registered successfully"
        ));
    }

    @PutMapping("/updateUser/{idUser}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable Long idUser,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @RequestParam(value = "firstname", required = false) String firstname,
            @RequestParam(value = "lastname", required = false) String lastname,
            @RequestParam(value = "address", required = false) String address,
            @RequestParam(value = "cin", required = false) Integer cin,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "companyName", required = false) String companyName,
            @RequestParam(value = "dateOfBirth", required = false) String dateOfBirth
    ) throws IOException {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("Current user not found: " + currentUsername));

        if (!currentUser.getIdUser().equals(idUser)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        UserDTO updatedUser = userService.updateUser(idUser, new UserDTO());
        return ResponseEntity.ok(updatedUser);
    }

    @GetMapping("/getProfile")
    public ResponseEntity<UserDTO> getProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        UserDTO userDTO = new UserDTO();
        userDTO.setIdUser(user.getIdUser());
        userDTO.setUsername(user.getUsername());
        userDTO.setCin(user.getCin());
        userDTO.setAddress(user.getAddress());
        userDTO.setEmail(user.getEmail());
        userDTO.setRole(user.getRole());
        userDTO.setIsAdmin(user.getIsAdmin());
        userDTO.setIsPartner(user.getIsPartner());
        userDTO.setImage(user.getImage());
        userDTO.setDateOfBirth(user.getDateOfBirth());
        userDTO.setFirstname(user.getFirstname());
        userDTO.setLastname(user.getLastname());
        userDTO.setEnabled(user.isEnabled());
        userDTO.setCompanyName(user.getCompanyName());
        userDTO.setRegion(user.getRegion());
        userDTO.setZone(user.getZone());
        userDTO.setSecteur(user.getSecteur());
        userDTO.setPoS(user.getPos());
        return ResponseEntity.ok(userDTO);
    }

    @GetMapping(value = "/profile/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getProfileImage() throws IOException {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        Path imagePath = null;
        if (user.getImage() != null && !user.getImage().isEmpty()) {
            imagePath = Paths.get("uploads", user.getImage());
        }

        // If user image doesn't exist or is not set, use default
        if (imagePath == null || !Files.exists(imagePath)) {
            try {
                // Load default image from classpath resources
                ClassPathResource defaultImage = new ClassPathResource("static/images/default.jpg");
                InputStream inputStream = defaultImage.getInputStream();
                byte[] imageBytes = StreamUtils.copyToByteArray(inputStream);
                return ResponseEntity.ok(imageBytes);
            } catch (IOException e) {
                // If default image is also not found, return 404
                return ResponseEntity.notFound().build();
            }
        }

        // If user image exists, return it
        byte[] imageBytes = Files.readAllBytes(imagePath);
        return ResponseEntity.ok(imageBytes);
    }

    @GetMapping("/exist-username")
    public ResponseEntity<Map<String, Boolean>> checkUsernameExists(@RequestParam String username) {
        boolean exists = userRepository.findByUsername(username).isPresent();
        return ResponseEntity.ok(Map.of("exists", exists));
    }

    @GetMapping("/exist-email")
    public ResponseEntity<Map<String, Boolean>> checkEmailExists(@RequestParam String email) {
        boolean exists = userRepository.findByEmail(email).isPresent();
        return ResponseEntity.ok(Map.of("exists", exists));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> payload) {
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Si cet email existe, un lien de réinitialisation a été envoyé."
        ));
    }
}