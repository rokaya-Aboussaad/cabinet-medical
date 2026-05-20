package com.cabinet.controller;

import com.cabinet.model.Medecin;
import com.cabinet.repository.CategorieRepository;
import com.cabinet.repository.MedecinRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** CRUD des médecins */
@Controller
@RequestMapping("/medecins")
public class MedecinController {

    private final MedecinRepository medecinRepository;
    private final CategorieRepository categorieRepository;

    public MedecinController(MedecinRepository medecinRepository, CategorieRepository categorieRepository) {
        this.medecinRepository = medecinRepository;
        this.categorieRepository = categorieRepository;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("medecins", medecinRepository.findAll());
        return "medecins/liste";
    }

    @GetMapping("/ajouter")
    public String formulaireAjout(Model model) {
        model.addAttribute("medecin", new Medecin());
        model.addAttribute("categories", categorieRepository.findAll());
        return "medecins/formulaire";
    }

    @PostMapping("/ajouter")
    public String ajouter(@Valid @ModelAttribute("medecin") Medecin medecin,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categorieRepository.findAll());
            return "medecins/formulaire";
        }
        chargerCategorie(medecin);
        medecinRepository.save(medecin);
        redirect.addFlashAttribute("message", "Médecin ajouté avec succès !");
        return "redirect:/medecins";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModifier(@PathVariable Long id, Model model) {
        Medecin medecin = medecinRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Médecin introuvable"));
        model.addAttribute("medecin", medecin);
        model.addAttribute("categories", categorieRepository.findAll());
        return "medecins/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id,
                           @Valid @ModelAttribute("medecin") Medecin medecin,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categorieRepository.findAll());
            return "medecins/formulaire";
        }
        medecin.setId(id);
        chargerCategorie(medecin);
        medecinRepository.save(medecin);
        redirect.addFlashAttribute("message", "Médecin modifié avec succès !");
        return "redirect:/medecins";
    }

    /** Charge la catégorie complète depuis la base (à partir de l'id du formulaire) */
    private void chargerCategorie(Medecin medecin) {
        if (medecin.getCategorie() != null && medecin.getCategorie().getId() != null) {
            medecin.setCategorie(categorieRepository.findById(medecin.getCategorie().getId()).orElseThrow());
        }
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        medecinRepository.deleteById(id);
        redirect.addFlashAttribute("message", "Médecin supprimé.");
        return "redirect:/medecins";
    }
}
