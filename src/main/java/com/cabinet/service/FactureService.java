package com.cabinet.service;

import com.cabinet.dto.FacturationForm;
import com.cabinet.model.*;
import com.cabinet.repository.FactureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Logique métier pour les factures : génération du code, calcul des totaux, sauvegarde.
 */
@Service
public class FactureService {

    private final FactureRepository factureRepository;

    public FactureService(FactureRepository factureRepository) {
        this.factureRepository = factureRepository;
    }

    /** Génère le prochain code facture : FAC001, FAC002, ... */
    public String genererCodeFacture() {
        long numero = factureRepository.count() + 1;
        return String.format("FAC%03d", numero);
    }

    /** Date du jour au format affiché (19/05/2026) */
    public String dateDuJourFormatee() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Transactional
    public Facture enregistrerFacture(FacturationForm form) {
        Facture facture = new Facture();
        facture.setCode(form.getCode());
        facture.setDate(LocalDate.now());

        double totalServices = 0;
        double totalMedicaments = 0;

        // Enregistrer chaque ligne de service
        for (FacturationForm.LigneServiceForm ligne : form.getLignesServices()) {
            if (ligne.getMedecinId() == null || ligne.getQuantite() == null || ligne.getQuantite() <= 0) {
                continue;
            }
            LigneFactureService ls = new LigneFactureService();
            ls.setFacture(facture);
            ls.setNomCategorie(ligne.getNomCategorie());
            ls.setNomMedecin(ligne.getNomMedecin());
            ls.setPrixUnitaire(ligne.getPrix());
            ls.setQuantite(ligne.getQuantite());
            double montant = ligne.getPrix() * ligne.getQuantite();
            ls.setMontant(montant);
            facture.getLignesServices().add(ls);
            totalServices += montant;
        }

        // Enregistrer chaque ligne de médicament
        for (FacturationForm.LigneMedicamentForm ligne : form.getLignesMedicaments()) {
            if (ligne.getMedicamentId() == null || ligne.getQuantite() == null || ligne.getQuantite() <= 0) {
                continue;
            }
            LigneFactureMedicament lm = new LigneFactureMedicament();
            lm.setFacture(facture);
            lm.setNomMedicament(ligne.getNomMedicament());
            lm.setPrixUnitaire(ligne.getPrix());
            lm.setQuantite(ligne.getQuantite());
            double montant = ligne.getPrix() * ligne.getQuantite();
            lm.setMontant(montant);
            facture.getLignesMedicaments().add(lm);
            totalMedicaments += montant;
        }

        facture.setTotalServices(totalServices);
        facture.setTotalMedicaments(totalMedicaments);
        facture.setTotal(totalServices + totalMedicaments);

        return factureRepository.save(facture);
    }

    public Optional<Facture> trouverParId(Long id) {
        return factureRepository.findById(id);
    }
}
