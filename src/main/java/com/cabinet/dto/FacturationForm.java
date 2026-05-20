package com.cabinet.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Objet utilisé sur la page de facturation pour transporter
 * les lignes de services et de médicaments avant enregistrement.
 */
public class FacturationForm {

    private String code;
    private String date;

    private List<LigneServiceForm> lignesServices = new ArrayList<>();
    private List<LigneMedicamentForm> lignesMedicaments = new ArrayList<>();

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<LigneServiceForm> getLignesServices() {
        return lignesServices;
    }

    public void setLignesServices(List<LigneServiceForm> lignesServices) {
        this.lignesServices = lignesServices;
    }

    public List<LigneMedicamentForm> getLignesMedicaments() {
        return lignesMedicaments;
    }

    public void setLignesMedicaments(List<LigneMedicamentForm> lignesMedicaments) {
        this.lignesMedicaments = lignesMedicaments;
    }

    /** Une ligne de service dans le formulaire */
    public static class LigneServiceForm {
        private Long categorieId;
        private Long medecinId;
        private String nomCategorie;
        private String nomMedecin;
        private Double prix;
        private Integer quantite;
        private Double montant;

        public Long getCategorieId() { return categorieId; }
        public void setCategorieId(Long categorieId) { this.categorieId = categorieId; }
        public Long getMedecinId() { return medecinId; }
        public void setMedecinId(Long medecinId) { this.medecinId = medecinId; }
        public String getNomCategorie() { return nomCategorie; }
        public void setNomCategorie(String nomCategorie) { this.nomCategorie = nomCategorie; }
        public String getNomMedecin() { return nomMedecin; }
        public void setNomMedecin(String nomMedecin) { this.nomMedecin = nomMedecin; }
        public Double getPrix() { return prix; }
        public void setPrix(Double prix) { this.prix = prix; }
        public Integer getQuantite() { return quantite; }
        public void setQuantite(Integer quantite) { this.quantite = quantite; }
        public Double getMontant() { return montant; }
        public void setMontant(Double montant) { this.montant = montant; }
    }

    /** Une ligne de médicament dans le formulaire */
    public static class LigneMedicamentForm {
        private Long medicamentId;
        private String nomMedicament;
        private Double prix;
        private Integer quantite;
        private Double montant;

        public Long getMedicamentId() { return medicamentId; }
        public void setMedicamentId(Long medicamentId) { this.medicamentId = medicamentId; }
        public String getNomMedicament() { return nomMedicament; }
        public void setNomMedicament(String nomMedicament) { this.nomMedicament = nomMedicament; }
        public Double getPrix() { return prix; }
        public void setPrix(Double prix) { this.prix = prix; }
        public Integer getQuantite() { return quantite; }
        public void setQuantite(Integer quantite) { this.quantite = quantite; }
        public Double getMontant() { return montant; }
        public void setMontant(Double montant) { this.montant = montant; }
    }
}
