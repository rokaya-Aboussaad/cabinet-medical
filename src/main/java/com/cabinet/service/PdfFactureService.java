package com.cabinet.service;

import com.cabinet.model.Facture;
import com.cabinet.model.LigneFactureMedicament;
import com.cabinet.model.LigneFactureService;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

/**
 * Génère un fichier PDF à partir d'une facture enregistrée.
 */
@Service
public class PdfFactureService {

    public byte[] genererPdf(Facture facture) throws DocumentException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, out);
        document.open();

        // Titre
        Font titreFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Paragraph titre = new Paragraph("FACTURE MÉDICALE", titreFont);
        titre.setAlignment(Element.ALIGN_CENTER);
        document.add(titre);
        document.add(Chunk.NEWLINE);

        // Code et date
        Font normal = FontFactory.getFont(FontFactory.HELVETICA, 12);
        String dateStr = facture.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        document.add(new Paragraph("Code : " + facture.getCode(), normal));
        document.add(new Paragraph("Date : " + dateStr, normal));
        document.add(Chunk.NEWLINE);

        // Tableau services
        if (!facture.getLignesServices().isEmpty()) {
            document.add(new Paragraph("Services médicaux", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
            PdfPTable tableServices = new PdfPTable(5);
            tableServices.setWidthPercentage(100);
            ajouterEntete(tableServices, "Catégorie", "Médecin", "Prix", "Qté", "Montant");
            for (LigneFactureService ls : facture.getLignesServices()) {
                tableServices.addCell(cellule(ls.getNomCategorie()));
                tableServices.addCell(cellule(ls.getNomMedecin()));
                tableServices.addCell(cellule(ls.getPrixUnitaire() + " DH"));
                tableServices.addCell(cellule(String.valueOf(ls.getQuantite())));
                tableServices.addCell(cellule(ls.getMontant() + " DH"));
            }
            document.add(tableServices);
            document.add(Chunk.NEWLINE);
        }

        // Tableau médicaments
        if (!facture.getLignesMedicaments().isEmpty()) {
            document.add(new Paragraph("Médicaments", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
            PdfPTable tableMed = new PdfPTable(4);
            tableMed.setWidthPercentage(100);
            ajouterEntete(tableMed, "Médicament", "Prix", "Qté", "Montant");
            for (LigneFactureMedicament lm : facture.getLignesMedicaments()) {
                tableMed.addCell(cellule(lm.getNomMedicament()));
                tableMed.addCell(cellule(lm.getPrixUnitaire() + " DH"));
                tableMed.addCell(cellule(String.valueOf(lm.getQuantite())));
                tableMed.addCell(cellule(lm.getMontant() + " DH"));
            }
            document.add(tableMed);
            document.add(Chunk.NEWLINE);
        }

        // Totaux
        document.add(new Paragraph("Services : " + facture.getTotalServices() + " DH", normal));
        document.add(new Paragraph("Médicaments : " + facture.getTotalMedicaments() + " DH", normal));
        Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
        document.add(new Paragraph("TOTAL : " + facture.getTotal() + " DH", totalFont));

        document.close();
        return out.toByteArray();
    }

    private void ajouterEntete(PdfPTable table, String... colonnes) {
        Font enteteFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
        for (String col : colonnes) {
            PdfPCell cell = new PdfPCell(new Phrase(col, enteteFont));
            cell.setBackgroundColor(new java.awt.Color(220, 220, 220));
            table.addCell(cell);
        }
    }

    private PdfPCell cellule(String texte) {
        return new PdfPCell(new Phrase(texte, FontFactory.getFont(FontFactory.HELVETICA, 10)));
    }
}
