package com.cabinet.controller;

import com.cabinet.model.Medecin;
import com.cabinet.model.Medicament;
import com.cabinet.repository.MedecinRepository;
import com.cabinet.repository.MedicamentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Petites API JSON utilisées par la page de facturation (JavaScript)
 * pour charger les médecins et les prix automatiquement.
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    private final MedecinRepository medecinRepository;
    private final MedicamentRepository medicamentRepository;

    public ApiController(MedecinRepository medecinRepository, MedicamentRepository medicamentRepository) {
        this.medecinRepository = medecinRepository;
        this.medicamentRepository = medicamentRepository;
    }

    /** Médecins filtrés par catégorie (pour la liste déroulante) */
    @GetMapping("/medecins")
    public List<Map<String, Object>> medecinsParCategorie(@RequestParam Long categorieId) {
        return medecinRepository.findByCategorieId(categorieId).stream()
                .map(this::medecinToMap)
                .collect(Collectors.toList());
    }

    /** Détail d'un médecin (nom, prix, catégorie) */
    @GetMapping("/medecins/{id}")
    public Map<String, Object> detailMedecin(@PathVariable Long id) {
        Medecin m = medecinRepository.findById(id).orElseThrow();
        return medecinToMap(m);
    }

    /** Détail d'un médicament (nom, prix) */
    @GetMapping("/medicaments/{id}")
    public Map<String, Object> detailMedicament(@PathVariable Long id) {
        Medicament med = medicamentRepository.findById(id).orElseThrow();
        Map<String, Object> map = new HashMap<>();
        map.put("id", med.getId());
        map.put("nomMedicament", med.getNomMedicament());
        map.put("prix", med.getPrix());
        return map;
    }

    private Map<String, Object> medecinToMap(Medecin m) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", m.getId());
        map.put("nom", m.getNom());
        map.put("prix", m.getPrix());
        map.put("categorieId", m.getCategorie().getId());
        map.put("nomCategorie", m.getCategorie().getNomCategorie());
        return map;
    }
}
