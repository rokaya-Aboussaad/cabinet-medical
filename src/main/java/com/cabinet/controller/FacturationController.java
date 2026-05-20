package com.cabinet.controller;

import com.cabinet.dto.FacturationForm;
import com.cabinet.model.Facture;
import com.cabinet.repository.CategorieRepository;
import com.cabinet.repository.MedicamentRepository;
import com.cabinet.service.FactureService;
import com.cabinet.service.PdfFactureService;
import com.lowagie.text.DocumentException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Page de caisse / facturation + enregistrement + PDF
 */
@Controller
@RequestMapping("/facturation")
public class FacturationController {

    private final FactureService factureService;
    private final PdfFactureService pdfFactureService;
    private final CategorieRepository categorieRepository;
    private final MedicamentRepository medicamentRepository;

    public FacturationController(FactureService factureService,
                                 PdfFactureService pdfFactureService,
                                 CategorieRepository categorieRepository,
                                 MedicamentRepository medicamentRepository) {
        this.factureService = factureService;
        this.pdfFactureService = pdfFactureService;
        this.categorieRepository = categorieRepository;
        this.medicamentRepository = medicamentRepository;
    }

    /** Affiche la page de facturation */
    @GetMapping
    public String pageFacturation(Model model) {
        model.addAttribute("code", factureService.genererCodeFacture());
        model.addAttribute("date", factureService.dateDuJourFormatee());
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("medicaments", medicamentRepository.findAll());
        return "facturation/index";
    }

    /**
     * Enregistre la facture (appelé en JSON depuis le JavaScript de la page)
     * Retourne l'id de la facture pour pouvoir imprimer le PDF
     */
    @PostMapping(value = "/enregistrer", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<MapBody> enregistrer(@RequestBody FacturationForm form) {
        // S'assurer que le code est bien renseigné
        if (form.getCode() == null || form.getCode().isBlank()) {
            form.setCode(factureService.genererCodeFacture());
        }
        Facture facture = factureService.enregistrerFacture(form);
        return ResponseEntity.ok(new MapBody(facture.getId(), facture.getCode(), facture.getTotal()));
    }

    /** Télécharge le PDF de la facture */
    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> telechargerPdf(@PathVariable Long id) throws DocumentException {
        Facture facture = factureService.trouverParId(id)
                .orElseThrow(() -> new IllegalArgumentException("Facture introuvable"));

        byte[] pdf = pdfFactureService.genererPdf(facture);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", facture.getCode() + ".pdf");

        return ResponseEntity.ok().headers(headers).body(pdf);
    }

    /** Petite classe pour renvoyer du JSON simple */
    public record MapBody(Long factureId, String code, Double total) {}
}
