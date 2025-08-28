package tn.ooredoo.gestionformulaire.dto;
import lombok.Data;
import java.util.Set;
import jakarta.validation.constraints.Email;
@Data
    public class BandeCommandeDTO {
       private Long idBC;
        private String libelle;
        private Integer quantite;
        private String typeProduit;
        private Double prixUnitaire;
        private Set<Long> formulaireIds; // Pour liaison
        @Email
        private String email;
    }