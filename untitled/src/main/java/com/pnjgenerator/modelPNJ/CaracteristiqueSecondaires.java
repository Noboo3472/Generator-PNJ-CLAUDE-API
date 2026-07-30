package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CaracteristiqueSecondaires {
    private int pointDeVie;
    private int classeArmure;
    private int initiative;
    private int vitesse;

    @JsonCreator
    public CaracteristiqueSecondaires(
            @JsonProperty("pointDeVie")int pointDeVie,
            @JsonProperty("classeArmure")int classeArmure,
            @JsonProperty("initiative")int initiative,
            @JsonProperty("vitesse")int vitesse
    ){
        this.pointDeVie=pointDeVie;
        this.classeArmure=classeArmure;
        this.initiative=initiative;
        this.vitesse=vitesse;
    }

    public int getPointDeVie(){
        return this.pointDeVie;
    }
    public int getClasseArmure(){
        return this.classeArmure;
    }
    public int getInitiative(){
        return this.initiative;
    }
    public int getVitesse(){
        return this.vitesse;
    }

    @Override
    public String toString() {
        return "CaracteristiqueSecondaires{" +
                "pointDeVie=" + pointDeVie +
                ", classeArmure=" + classeArmure +
                ", initiative=" + initiative +
                ", vitesse=" + vitesse +
                '}';
    }
}
