package com.pnjgenerator.services;

import com.pnjgenerator.modelPNJ.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;
import java.util.List;

public class PdfGenerator {

    private static final float MARGE_GAUCHE = 50;
    private static final float LARGEUR_PAGE_UTILE = 500;

    public void genererPdf(PNJ pnj, String cheminSortie) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contenu = new PDPageContentStream(document, page)) {
                float y = 780;

                y = ecrireTitre(contenu, pnj.getNom(), y);
                y = ecrireCaracteristiques(contenu, pnj. getCaracterisques(), y);
                y = ecrireCaracteristiquesSecondaires(contenu, pnj.getCaracteristiqueSecondaires(), y);
                y = ecrireCompetences(contenu, pnj.getCompetences(), y);
                y = ecrireCapacites(contenu, pnj.getCapacites(), y);
                y = ecrireEquipement(contenu, pnj.getEquipement(), y);
                y = ecrireFicheDescription(contenu, pnj.getFicheDescription(), y);
            }

            document.save(cheminSortie);
        }
    }

    private float ecrireTitre(PDPageContentStream contenu, String nom, float y) throws IOException {
        contenu.beginText();
        contenu.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 18);
        contenu.newLineAtOffset(MARGE_GAUCHE, y);
        contenu.showText("Fiche de personnage : " + nom);
        contenu.endText();
        return y - 30;
    }

    private float ecrireSousTitre(PDPageContentStream contenu, String texte, float y) throws IOException {
        contenu.beginText();
        contenu.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 14);
        contenu.newLineAtOffset(MARGE_GAUCHE, y);
        contenu.showText(texte);
        contenu.endText();
        return y - 18;
    }

    private float ecrireLigne(PDPageContentStream contenu, String texte, float y) throws IOException {
        contenu.beginText();
        contenu.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 11);
        contenu.newLineAtOffset(MARGE_GAUCHE, y);
        contenu.showText(texte);
        contenu.endText();
        return y - 15;
    }

    private float ecrireCaracteristiques(PDPageContentStream contenu, Caracteristiques carac, float y) throws IOException {
        y = ecrireSousTitre(contenu, "Caracteristiques", y);
        y = ecrireLigne(contenu, "Force: " + carac.getForce() + "   Dexterite: " + carac.getDexterite() + "   Constitution: " + carac.getConstitution(), y);
        y = ecrireLigne(contenu, "Intelligence: " + carac.getIntelligence() + "   Sagesse: " + carac.getSagesse() + "   Charisme: " + carac.getCharisme(), y);
        return y - 10;
    }

    private float ecrireCaracteristiquesSecondaires(PDPageContentStream contenu, CaracteristiqueSecondaires stats, float y) throws IOException {
        y = ecrireSousTitre(contenu, "Statistiques secondaires", y);
        y = ecrireLigne(contenu, "Points de vie: " + stats.getPointDeVie() + "   Classe d'armure: " + stats.getClasseArmure(), y);
        y = ecrireLigne(contenu, "Initiative: " + stats.getInitiative() + "   Vitesse: " + stats.getVitesse(), y);
        return y - 10;
    }

    private float ecrireCompetences(PDPageContentStream contenu, Competences comp, float y) throws IOException {
        y = ecrireSousTitre(contenu, "Competences", y);
        y = ecrireLigne(contenu, "Acrobatie: " + comp.getAcrobatie() + "   Arcanes: " + comp.getArcanes() + "   Athletisme: " + comp.getAthletisme(), y);
        y = ecrireLigne(contenu, "Discretion: " + comp.getDiscretion() + "   Dressage: " + comp.getDressage() + "   Escamotage: " + comp.getEscamotage(), y);
        y = ecrireLigne(contenu, "Histoire: " + comp.getHistoire() + "   Intimidation: " + comp.getIntimidation() + "   Intuition: " + comp.getIntuition(), y);
        y = ecrireLigne(contenu, "Investigation: " + comp.getInvestigation() + "   Medecine: " + comp.getMedecine() + "   Nature: " + comp.getNature(), y);
        y = ecrireLigne(contenu, "Perception: " + comp.getPerception() + "   Persuasion: " + comp.getPersuasion() + "   Religion: " + comp.getReligion(), y);
        y = ecrireLigne(contenu, "Representation: " + comp.getRepresentation() + "   Survie: " + comp.getSurvie() + "   Tromperie: " + comp.getTromperie(), y);
        return y - 10;
    }

    private float ecrireCapacites(PDPageContentStream contenu, List<Capacites> capacites, float y) throws IOException {
        y = ecrireSousTitre(contenu, "Capacites", y);
        for (Capacites capacite : capacites) {
            y = ecrireLigne(contenu, capacite.getNomCapacite() + " : " + capacite.getEffetsCapacite(), y);
        }
        return y - 10;
    }

    private float ecrireEquipement(PDPageContentStream contenu, List<Equipement> equipements, float y) throws IOException {
        y = ecrireSousTitre(contenu, "Equipement", y);
        for (Equipement equipement : equipements) {
            y = ecrireLigne(contenu, equipement.getNameEquipement() + " : " + equipement.getEffetsEquipement() + " (Loot: " + equipement.getLoot() + ")", y);
        }
        return y - 10;
    }

    private float ecrireFicheDescription(PDPageContentStream contenu, FicheDescription description, float y) throws IOException {
        y = ecrireSousTitre(contenu, "Description", y);
        y = ecrireLigne(contenu, "Apparence: " + description.getApparences(), y);
        y = ecrireLigne(contenu, "Background: " + description.getBackground(), y);
        y = ecrireLigne(contenu, "Allies: " + description.getAllies(), y);
        y = ecrireLigne(contenu, "Ennemis: " + description.getEnnemis(), y);
        return y;
    }
}