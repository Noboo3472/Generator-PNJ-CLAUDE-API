package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class PNJ {
    private String nom;
    private Caracteristiques caracteristiques;
    private Competences competences;
    private CaracteristiqueSecondaires caracteristiqueSecondaires;
    private List<Capacites> capacites;
    private List<Equipement> equipement;
    private FicheDescription ficheDescription;

    @JsonCreator
    public PNJ(
            @JsonProperty("nom")String nom,
            @JsonProperty("caracteristiques")Caracteristiques caracteristiques,
            @JsonProperty("competences")Competences competences,
            @JsonProperty("caracteristiqueSecondaires")CaracteristiqueSecondaires caracteristiqueSecondaires,
            @JsonProperty("capacites")List<Capacites> capacites,
            @JsonProperty("equipement")List<Equipement> equipement,
            @JsonProperty("ficheDescription")FicheDescription ficheDescription){
        this.nom=nom;
        this.caracteristiques=caracteristiques;
        this.competences=competences;
        this.caracteristiqueSecondaires=caracteristiqueSecondaires;
        this.capacites= capacites;
        this.equipement=equipement;
        this.ficheDescription=ficheDescription;
    }

    public String getNom(){return this.nom;}
    public Caracteristiques getCaracterisques(){return this.caracteristiques;}
    public Competences getCompetences(){return this.competences;}
    public CaracteristiqueSecondaires getCaracteristiqueSecondaires(){return this.caracteristiqueSecondaires;}
    public List<Capacites> getCapacites(){return this.capacites;}
    public List<Equipement> getEquipement(){return this.equipement;}
    public FicheDescription getFicheDescription(){return this.ficheDescription;}

    @Override
    public String toString() {
        return "PNJ{" +
                "nom='" + nom + '\'' +
                ", caracteristiques=" + caracteristiques +
                ", competences=" + competences +
                ", caracteristiqueSecondaires=" + caracteristiqueSecondaires +
                ", capacites=" + capacites +
                ", equipement=" + equipement +
                ", ficheDescription=" + ficheDescription +
                '}';
    }
}
