package com.cabinet.controller;

import com.cabinet.model.Medicament;
import com.cabinet.repository.MedicamentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** CRUD des médicaments */
@Controller
@RequestMapping("/medicaments")
public class MedicamentController {

    private final MedicamentRepository medicamentRepository;

    public MedicamentController(MedicamentRepository medicamentRepository) {
        this.medicamentRepository = medicamentRepository;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("medicaments", medicamentRepository.findAll());
        return "medicaments/liste";
    }

    @GetMapping("/ajouter")
    public String formulaireAjout(Model model) {
        model.addAttribute("medicament", new Medicament());
        return "medicaments/formulaire";
    }

    @PostMapping("/ajouter")
    public String ajouter(@Valid @ModelAttribute("medicament") Medicament medicament,
                          BindingResult result,
                          RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "medicaments/formulaire";
        }
        medicamentRepository.save(medicament);
        redirect.addFlashAttribute("message", "Médicament ajouté avec succès !");
        return "redirect:/medicaments";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModifier(@PathVariable Long id, Model model) {
        Medicament medicament = medicamentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Médicament introuvable"));
        model.addAttribute("medicament", medicament);
        return "medicaments/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id,
                           @Valid @ModelAttribute("medicament") Medicament medicament,
                           BindingResult result,
                           RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "medicaments/formulaire";
        }
        medicament.setId(id);
        medicamentRepository.save(medicament);
        redirect.addFlashAttribute("message", "Médicament modifié avec succès !");
        return "redirect:/medicaments";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id, RedirectAttributes redirect) {
        medicamentRepository.deleteById(id);
        redirect.addFlashAttribute("message", "Médicament supprimé.");
        return "redirect:/medicaments";
    }
}
