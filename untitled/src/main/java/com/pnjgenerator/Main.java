package com.pnjgenerator;

import com.pnjgenerator.modelPNJ.PNJ;
import com.pnjgenerator.services.ClaudeApiClient;
import com.pnjgenerator.services.PNJParser;
import com.pnjgenerator.services.PdfGenerator;
import com.pnjgenerator.services.PromptBuilder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String apparencesPhysique = "";
        while (apparencesPhysique.isBlank()) {
            System.out.println("Decris l'apparence physique du PNJ :");
            apparencesPhysique = scanner.nextLine();
        }

        System.out.println("Decris ses forces (optionnel, Entree pour passer) :");
        String forces = scanner.nextLine();

        System.out.println("Decris ses faiblesses (optionnel, Entree pour passer) :");
        String faiblesses = scanner.nextLine();

        String background = "";
        while (background.isBlank()) {
            System.out.println("Decris le background du PNJ :");
            background = scanner.nextLine();
        }

        System.out.println("Decris son contexte d'apparition (optionnel, Entree pour passer) :");
        String contexteApparition = scanner.nextLine();

        try {
            Description description = new Description(apparencesPhysique, forces, faiblesses, background, contexteApparition);

            PromptBuilder promptBuilder = new PromptBuilder(description);
            String prompt = promptBuilder.createPrompt();

            System.out.println("Appel à l'API Claude en cours...");
            ClaudeApiClient claudeApiClient = new ClaudeApiClient();
            String reponseBrute = claudeApiClient.envoyerPrompt(prompt);

            String jsonPNJ = extraireTexteDeReponse(reponseBrute);

            PNJParser parser = new PNJParser();
            PNJ pnj = parser.parse(jsonPNJ);

            PdfGenerator pdfGenerator = new PdfGenerator();
            pdfGenerator.genererPdf(pnj, "fiche-pnj.pdf");

            System.out.println("PDF généré avec succès : fiche-pnj.pdf");

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur de saisie : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    private static String extraireTexteDeReponse(String reponseBrute) throws Exception {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        com.fasterxml.jackson.databind.JsonNode racine = mapper.readTree(reponseBrute);
        return racine.get("content").get(0).get("text").asText();
    }
}