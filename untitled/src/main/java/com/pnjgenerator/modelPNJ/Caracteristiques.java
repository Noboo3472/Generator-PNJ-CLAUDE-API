package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Caracteristiques {
    private int force;
    private int dexterite;
    private int constitution;
    private int intelligence;
    private int sagesse;
    private int charisme;

    @JsonCreator
    public Caracteristiques(
            @JsonProperty("force") int force,
            @JsonProperty("dexterite")int dexterite,
            @JsonProperty("constitution")int constitution,
            @JsonProperty("intelligence")int intelligence,
            @JsonProperty("sagesse")int sagesse,
            @JsonProperty("charisme")int charisme){
        this.force=force;
        this.dexterite = dexterite;
        this.constitution=constitution;
        this.intelligence=intelligence;
        this.sagesse=sagesse;
        this.charisme=charisme;
    }

    public int getForce(){return this.force;}
    public int getDexterite(){return this.dexterite;}
    public int getConstitution(){return this.constitution;}
    public int getIntelligence(){return this.intelligence;}
    public int getSagesse(){return this.sagesse;}
    public int getCharisme(){return this.charisme;}

    @Override
    public String toString() {
        return "Caracteristiques{" +
                "force=" + force +
                ", dexterite=" + dexterite +
                ", constitution=" + constitution +
                ", intelligence=" + intelligence +
                ", sagesse=" + sagesse +
                ", charisme=" + charisme +
                '}';
    }

}
