package com.cabinet.controller;

import com.cabinet.model.Categorie;
import com.cabinet.repository.CategorieRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CRUD des catégories (Consultation, Scanner, etc.)
 * URLs : /categories, /categories/ajouter, /categories/modifier/{id}, etc.
 */
@Controller
@RequestMapping("/categories")
public class CategorieController {

    private final CategorieRepository categorieRepository;

    public CategorieController(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    /** Liste toutes les catégories */
    @GetMapping
    public String liste(Model model) {
        model.addAttribute("categories", categorieRepository.findAll());
        return "categories/liste";
    }

    /** Formulaire d'ajout */
    @GetMapping("/ajouter")
    public String formulaireAjout(Model model) {
        model.addAttribute("categorie", new Categorie());
        return "categories/formulaire";
    }

    /** Enregistrer une nouvelle catégorie */
    @PostMapping("/ajouter")
    public String ajouter(@Valid @ModelAttribute("categorie") Categorie categorie,
                          BindingResult result,
                          RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "categories/formulaire";
        }
        categorieRepository.save(categorie);
        redirect.addFlashAttribute("message", "Catégorie ajoutée avec succès !");
        return "redirect:/categories";
    }

    /** Formulaire de modification */
    @GetMapping("/modifier/{id}")
    public String formulaireModifier(@PathVariable Long id, Model model) {
        Categorie categorie = categorieRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Catégorie introuvable"));
        model.addAttribute("categorie", categorie);
        return "categories/formulaire";
    }

    /** Mettre à jour une catégorie */
    @PostMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id,
                           @Valid @ModelAttribute("categorie") Categorie categorie,
                           BindingResult result,
                           RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "categories/formulaire";
        }
        categorie.setId(id);
        categorieRepository.save(categorie);
        redirect.addFlashAttribute("message", "Catégorie modifiée avec succès !");
        return "redirect:/categories";
    }

    /** Supprimer une catégorie */
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        categorieRepository.deleteById(id);
        redirect.addFlashAttribute("message", "Catégorie supprimée.");
        return "redirect:/categories";
    }
}
