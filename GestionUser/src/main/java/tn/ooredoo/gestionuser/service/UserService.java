package tn.ooredoo.gestionuser.service;
import tn.ooredoo.gestionuser.dto.UserDTO;
import tn.ooredoo.gestionuser.model.User;
import tn.ooredoo.gestionuser.repository.RegionRepository;

import java.util.List;

public interface UserService {
    
    List<UserDTO> getAllUsers();
    List<UserDTO> findUsersByUsername(String username);
    List<UserDTO> findUsersByIsAdmin(Boolean isAdmin);
    List<UserDTO> findUsersByIsPartner(Boolean isPartner);
    List<UserDTO> findUsersByRoleName(String name);

    UserDTO blockUser(Long idUser);
    UserDTO unblockUser(Long idUser);
    UserDTO getUserById(Long idUser);
    UserDTO createUser(UserDTO userDTO);
    UserDTO updateUser(Long idUser, UserDTO userDTO);
    UserDTO findUserByEmail(String email);
    UserDTO findUserByCin(Integer cin);

    // UserDTO updateUserProfile(Long idUser, String firstname,
    //                           String lastname, String address,
    //                           Integer cin, String email, String companyName,String dateOfBirth, org.springframework.web.multipart.MultipartFile image) throws java.io.IOException;

     boolean isAlreadyChef(User user);
    void deleteUser(Long idUser);
    }