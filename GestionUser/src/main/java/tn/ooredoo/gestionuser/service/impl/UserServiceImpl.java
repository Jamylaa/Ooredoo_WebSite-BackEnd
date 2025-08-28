package tn.ooredoo.gestionuser.service.impl;

import org.springframework.stereotype.Service;
import tn.ooredoo.gestionuser.dto.UserDTO;
import tn.ooredoo.gestionuser.exception.ResourceNotFoundException;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.*;
import tn.ooredoo.gestionuser.service.UserService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final RegionRepository regionRepository;
    private final ZoneRepository zoneRepository;
    private final SecteurRepository secteurRepository;
    private final PosRepository posRepository;
    private final UserRepository userRepository;

    public UserServiceImpl(RegionRepository regionRepository,
                           ZoneRepository zoneRepository,
                           SecteurRepository secteurRepository,
                           PosRepository posRepository,
                           UserRepository userRepository) {
        this.regionRepository = regionRepository;
        this.zoneRepository = zoneRepository;
        this.secteurRepository = secteurRepository;
        this.posRepository = posRepository;
        this.userRepository = userRepository;
    }

    @Override
    public boolean isAlreadyChef(User user) {
        return regionRepository.existsByChefRegion(user)
                || zoneRepository.existsByChefZone(user)
                || secteurRepository.existsByChefSecteur(user)
                || posRepository.existsByChefPoS(user);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());}

    @Override
    public UserDTO getUserById(Long idUser) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + idUser));
        return mapToDTO(user);}

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = convertToEntity(userDTO);
        User savedUser = userRepository.save(user);
        return mapToDTO(savedUser);}


    @Override
    public UserDTO updateUser(Long idUser, UserDTO userDTO) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + idUser));

        // Mise à jour des champs de l'utilisateur à partir du DTO
        if (userDTO.getFirstname() != null) user.setFirstname(userDTO.getFirstname());
        if (userDTO.getLastname() != null) user.setLastname(userDTO.getLastname());
        if (userDTO.getAddress() != null) user.setAddress(userDTO.getAddress());
        if (userDTO.getCin() != null) user.setCin(userDTO.getCin());
        if (userDTO.getEmail() != null) user.setEmail(userDTO.getEmail());
        if (userDTO.getCompanyName() != null) user.setCompanyName(userDTO.getCompanyName());
        if (userDTO.getImage() != null) user.setImage(userDTO.getImage());
        if (userDTO.getDateOfBirth() != null) user.setDateOfBirth(userDTO.getDateOfBirth());
        
        // Mettre à jour les relations si elles sont fournies
        if (userDTO.getRole() != null) user.setRole(userDTO.getRole());
        if (userDTO.getRegion() != null) user.setRegion(userDTO.getRegion());
        if (userDTO.getZone() != null) user.setZone(userDTO.getZone());
        if (userDTO.getSecteur() != null) user.setSecteur(userDTO.getSecteur());
        if (userDTO.getPoS() != null) user.setPos(userDTO.getPoS());

        User updatedUser = userRepository.save(user);
        return mapToDTO(updatedUser);
    }

    @Override
    public void deleteUser(Long idUser) {
        if (!userRepository.existsById(idUser)) {
            throw new ResourceNotFoundException("User not found with id: " + idUser);
        }
        userRepository.deleteById(idUser); }

    @Override
    public UserDTO findUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return mapToDTO(user); }

    @Override
    public List<UserDTO> findUsersByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(this::mapToDTO)
                .map(List::of)
                .orElse(List.of());}

    @Override
    public List<UserDTO> findUsersByIsAdmin(Boolean isAdmin) {
        return userRepository.findByIsAdmin(isAdmin).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList()); }

    @Override
    public List<UserDTO> findUsersByIsPartner(Boolean isPartner) {
        return userRepository.findByIsPartner(isPartner).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList()); }

    @Override
    public UserDTO findUserByCin(Integer cin) {
        User user = userRepository.findByCin(cin)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with CIN: " + cin));
        return mapToDTO(user); }

    @Override
    public List<UserDTO> findUsersByRoleName(String name) {
        return userRepository.findByRole_Name(name).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO blockUser(Long idUser) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + idUser));
        user.setEnabled(false);
        return mapToDTO(userRepository.save(user)); }

    @Override
    public UserDTO unblockUser(Long idUser) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + idUser));
        user.setEnabled(true);
        return mapToDTO(userRepository.save(user));
    }

    private UserDTO mapToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setIdUser(user.getIdUser());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setEnabled(user.isEnabled());
        dto.setFirstname(user.getFirstname());
        dto.setLastname(user.getLastname());
        dto.setCin(user.getCin());
        dto.setRole(user.getRole());
        dto.setImage(user.getImage());
        dto.setIsAdmin(user.getIsAdmin());
        dto.setIsPartner(user.getIsPartner());
        dto.setAddress(user.getAddress());
        dto.setDateOfBirth(user.getDateOfBirth());
        dto.setCompanyName(user.getCompanyName());
        dto.setRegion(user.getRegion());
        dto.setZone(user.getZone());
        dto.setSecteur(user.getSecteur());
        dto.setPoS(user.getPos());
        return dto;}

    private User convertToEntity(UserDTO userDTO) {
        User user = new User();
        user.setIdUser(userDTO.getIdUser());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setCin(userDTO.getCin());
        user.setAddress(userDTO.getAddress());
        user.setEmail(userDTO.getEmail());
        user.setRole(userDTO.getRole());
        user.setIsAdmin(userDTO.getIsAdmin());
        user.setIsPartner(userDTO.getIsPartner());
        user.setImage(userDTO.getImage());
        user.setDateOfBirth(userDTO.getDateOfBirth());
        user.setFirstname(userDTO.getFirstname());
        user.setLastname(userDTO.getLastname());
        user.setCompanyName(userDTO.getCompanyName());
        user.setRegion(userDTO.getRegion());
        user.setZone(userDTO.getZone());
        user.setSecteur(userDTO.getSecteur());
        user.setPos(userDTO.getPoS());
        user.setEnabled(userDTO.getEnabled() != null ? userDTO.getEnabled() : true);
        return user; }

}