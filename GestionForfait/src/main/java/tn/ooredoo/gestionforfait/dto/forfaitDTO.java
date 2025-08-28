package tn.ooredoo.gestionforfait.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Lombok;


@Data
public class forfaitDTO {
@Id
@GeneratedValue

    private Long idForfait;
    private String nom;
    private String data;
    private String prix;
    private String description;

    public forfaitDTO() {}

    public forfaitDTO(Long idForfait, String nom, String data, String prix, String description) {
        this.idForfait = idForfait;
        this.nom = nom;
        this.data = data;
        this.prix = prix;
        this.description = description;
    }

    public Long getIdForfait() {return idForfait;}

    public void setIdForfait(Long idForfait) {this.idForfait = idForfait;}

    public String getNom() {return nom;}

    public void setNom(String nom) {this.nom = nom;}

    public String getData() {return data;}

    public void setData(String data) {this.data = data;}

    public String getPrix() {return prix;}

    public void setPrix(String prix) {this.prix = prix;}

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}
}
