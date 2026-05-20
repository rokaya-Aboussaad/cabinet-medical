package com.cabinet.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Facture enregistrée en base (code FAC001, date, totaux).
 * Les lignes de services et médicaments sont dans des tables séparées.
 */
@Entity
@Table(name = "facture")
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Numéro de facture, ex: FAC001 */
    @Column(nullable = false, unique = true)
    private String code;

    /** Date de la facture */
    @Column(nullable = false)
    private LocalDate date;

    private Double totalServices = 0.0;
    private Double totalMedicaments = 0.0;
    private Double total = 0.0;

    /** Lignes des services médicaux (médecin + catégorie + quantité) */
    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneFactureService> lignesServices = new ArrayList<>();

    /** Lignes des médicaments */
    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneFactureMedicament> lignesMedicaments = new ArrayList<>();

    public Facture() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getTotalServices() {
        return totalServices;
    }

    public void setTotalServices(Double totalServices) {
        this.totalServices = totalServices;
    }

    public Double getTotalMedicaments() {
        return totalMedicaments;
    }

    public void setTotalMedicaments(Double totalMedicaments) {
        this.totalMedicaments = totalMedicaments;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public List<LigneFactureService> getLignesServices() {
        return lignesServices;
    }

    public void setLignesServices(List<LigneFactureService> lignesServices) {
        this.lignesServices = lignesServices;
    }

    public List<LigneFactureMedicament> getLignesMedicaments() {
        return lignesMedicaments;
    }

    public void setLignesMedicaments(List<LigneFactureMedicament> lignesMedicaments) {
        this.lignesMedicaments = lignesMedicaments;
    }
}
