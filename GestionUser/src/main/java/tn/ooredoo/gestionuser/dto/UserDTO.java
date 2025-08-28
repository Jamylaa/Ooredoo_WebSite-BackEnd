package tn.ooredoo.gestionuser.dto;

import tn.ooredoo.gestionuser.model.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import lombok.Data;
import tn.ooredoo.gestionuser.model.Role;

import java.time.LocalDate;

@Data
public class UserDTO {
    private Long idUser;
    private String username;
    private Integer cin;
    private String address;
    private String email;
    private String password;
    private Boolean isAdmin;
    private Boolean isPartner;
    private Boolean enabled;
    private Boolean accountLocked;
    private String companyName;
    private String image;
    private LocalDate dateOfBirth;
    private String firstname;
    private String lastname;

    private Role role;
    private Region region;
    private Zone zone;
    private Secteur secteur;
    private PoS poS;
    private Long idRegion;
    private Long idZone;
    private Long idSecteur;
    private Long idPoS;
    private String regionName;
    private String zoneName;
    private String secteurName;
    private String posName;
}