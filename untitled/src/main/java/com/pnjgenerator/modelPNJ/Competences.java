package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Competences {
    private int acrobatie;
    private int arcanes;
    private int athletisme;
    private int discretion;
    private int dressage;
    private int escamotage;
    private int histoire;
    private int intimidation;
    private int intuition;
    private int investigation;
    private int medecine;
    private int nature;
    private int perception;
    private int persuasion;
    private int religion;
    private int representation;
    private int survie;
    private int tromperie;

    @JsonCreator
    public Competences(
            @JsonProperty("acrobatie")int acrobatie,
            @JsonProperty("arcanes")int arcanes,
            @JsonProperty("athletisme")int athletisme,
            @JsonProperty("discretion")int discretion,
            @JsonProperty("dressage")int dressage,
            @JsonProperty("escamotage")int escamotage,
            @JsonProperty("histoire")int histoire,
            @JsonProperty("intimidation")int intimidation,
            @JsonProperty("intuition")int intuition,
            @JsonProperty("investigation")int investigation,
            @JsonProperty("medecine")int medecine,
            @JsonProperty("nature")int nature,
            @JsonProperty("perception")int perception,
            @JsonProperty("persuasion")int persuasion,
            @JsonProperty("religion")int religion,
            @JsonProperty("representation")int representation,
            @JsonProperty("survie")int survie,
            @JsonProperty("tromperie")int tromperie
    ){
        this.acrobatie=acrobatie;
        this.arcanes=arcanes;
        this.athletisme=athletisme;
        this.discretion=discretion;
        this.dressage= dressage;
        this.escamotage=escamotage;
        this.histoire=histoire;
        this.intimidation=intimidation;
        this.intuition=intuition;
        this.investigation=investigation;
        this.medecine=medecine;
        this.nature=nature;
        this.perception=perception;
        this.persuasion=persuasion;
        this.religion=religion;
        this.representation=representation;
        this.survie=survie;
        this.tromperie=tromperie;
    }

    public int getAcrobatie() { return acrobatie; }
    public int getArcanes() { return arcanes; }
    public int getAthletisme() { return athletisme; }
    public int getDiscretion() { return discretion; }
    public int getDressage() { return dressage; }
    public int getEscamotage() { return escamotage; }
    public int getHistoire() { return histoire; }
    public int getIntimidation() { return intimidation; }
    public int getIntuition() { return intuition; }
    public int getInvestigation() { return investigation; }
    public int getMedecine() { return medecine; }
    public int getNature() { return nature; }
    public int getPerception() { return perception; }
    public int getPersuasion() { return persuasion; }
    public int getReligion() { return religion; }
    public int getRepresentation() { return representation; }
    public int getSurvie() { return survie; }
    public int getTromperie() { return tromperie; }

    @Override
    public String toString() {
        return "Competences{" +
                "acrobatie=" + acrobatie +
                ", arcanes=" + arcanes +
                ", athletisme=" + athletisme +
                ", discretion=" + discretion +
                ", dressage=" + dressage +
                ", escamotage=" + escamotage +
                ", histoire=" + histoire +
                ", intimidation=" + intimidation +
                ", intuition=" + intuition +
                ", investigation=" + investigation +
                ", medecine=" + medecine +
                ", nature=" + nature +
                ", perception=" + perception +
                ", persuasion=" + persuasion +
                ", religion=" + religion +
                ", representation=" + representation +
                ", survie=" + survie +
                ", tromperie=" + tromperie +
                '}';
    }
}
