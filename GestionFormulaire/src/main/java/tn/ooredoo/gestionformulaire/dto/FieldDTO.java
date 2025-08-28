package tn.ooredoo.gestionformulaire.dto;

import lombok.Data;

import java.util.List;

@Data
public class FieldDTO {
         private Long idField;
    private String name;
    private String type;

    private String label; // 🆕 Label visible pour l'utilisateur
    private List<String> options; // 🆕 Pour les champs select
    }
