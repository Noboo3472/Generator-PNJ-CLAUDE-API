package com.pnjgenerator.services;

import com.pnjgenerator.Description;

public class PromptBuilder {
    private Description description;

    public PromptBuilder(Description description){
        this.description=description;
    }

    public String createPrompt(){
        return """
                Tu es un générateur de PNJ pour un système de jeu DnD. Voici la description du PNJ :
                - Apparences Physique : %s
                - Background : %s
                - Ses forces : %s
                - Ses faiblesses : %s
                - Son contexte dans le JDR : %s
                Répond moi uniquement sans texte avant ou après, sans balise Markdown, avec un JSON structuré comme suit :
                {"nom":String nom,
                "caracteristiques" : {"force": int force, "dexterite" : int dexterite, "constitution" : int constitution, "intelligence" : int intelligence, "sagesse" : int sagesse, "charisme" : int charisme},
                "caracteristiqueSecondaires" : {"pointDeVie": int pointDeVie, "classeArmure" : int classeArmure, "initiative" : int initiative, "vitesse" : int vitesse},
                "competences" :{"acrobatie" : int acrobatie, "arcanes" : int arcanes, "athletisme":int athletisme, "discretion" : int discretion, "dressage" : int dressage, "escamotage": int escamotage, "histoire" : int histoire, "intimidation" : int intimidation, "intuition" : int intuition, "investigation" : int investigation, "medecine" : int medecine, "nature" : int nature, "perception" : int perception, "persuasion" : int persuasion, "religion" : int religion, "representation" : int representation, "survie" : int survie, "tromperie" : int tromperie},
                "capacites" : [{"nomCapacite" : String nomCapacite, "effetsCapacite" : String effetsCapacite}],
                "equipement" : [{"nameEquipement": String nameEquipement,"effetsEquipement" : String effetsEquipement,"loot": String loot}],
                "ficheDescription" : {"apparences":String apparences,"background":String background,"allies" : String allies, "ennemis" :  String ennemis}
                }
                """.formatted(
                description.getApparencesPhysique(),
                description.getBackground(),
                description.getForces(),
                description.getFaiblesses(),
                description.getContexteApparition()
        );
    }
}