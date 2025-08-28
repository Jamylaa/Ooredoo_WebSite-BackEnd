    package tn.ooredoo.gestionuser.model;
    import com.fasterxml.jackson.annotation.JsonIdentityInfo;
    import com.fasterxml.jackson.annotation.ObjectIdGenerators;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;
    import java.time.LocalDate;
    @Entity
    @Table(name = "Users")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIdentityInfo(
            generator = ObjectIdGenerators.PropertyGenerator.class,
            property = "idUser")
    public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id_user")
        private Long idUser;

        @Column(nullable = false)
        private boolean enabled = true; // true = actif, false = bloqué
        private String username;
        private Integer cin;
        private String address;
        private String email;
        private String password;
        private Boolean isAdmin;
        private Boolean isPartner;
        private String image;
        private LocalDate dateOfBirth;
        private String firstname;
        private String lastname;
        private String companyName;
        // Un seul rôle par user
        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "idRole")
        private Role role;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idRegion", nullable = true)
         private Region region;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idZone", nullable = true)
        //@JsonIgnore
        private Zone zone;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idSecteur", nullable = true)
         private Secteur secteur;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idPos", nullable = true)
         private PoS pos;
    }