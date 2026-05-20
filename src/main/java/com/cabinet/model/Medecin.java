package com.cabinet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Médecin avec nom, catégorie (spécialité) et prix du service.
 * Table : medecin
 */
@Entity
@Table(name = "medecin")
public class Medecin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Exemple : "Dr Ahmed" */
    @NotBlank(message = "Le nom est obligatoire")
    @Column(nullable = false)
    private String nom;

    /**
     * Chaque médecin est lié à une catégorie (Consultation, Scanner, etc.)
     * @ManyToOne = plusieurs médecins peuvent avoir la même catégorie
     */
    @NotNull(message = "La catégorie est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;

    /** Prix en dirhams, ex: 300 */
    @NotNull(message = "Le prix est obligatoire")
    @Positive(message = "Le prix doit être positif")
    @Column(nullable = false)
    private Double prix;

    public Medecin() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }
}
