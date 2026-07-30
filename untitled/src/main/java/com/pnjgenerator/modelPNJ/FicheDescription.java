package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class FicheDescription {
    private String apparences;
    private String background;
    private String allies;
    private String ennemis;

    @JsonCreator
    public FicheDescription(
            @JsonProperty("apparences") String apparences,
            @JsonProperty("background") String background,
            @JsonProperty("allies") String allies,
            @JsonProperty("ennemis") String ennemis){
        this.apparences=apparences;
        this.background = background;
        this.allies=allies;
        this.ennemis=ennemis;
    }

    public String getApparences(){
        return this.apparences;
    }
    public String getBackground(){
        return this.background;
    }
    public String getAllies(){
        return this.allies;
    }
    public String getEnnemis(){
        return this.ennemis;
    }

    @Override
    public String toString() {
        return "FicheDescription{" +
                "apparences='" + apparences + '\'' +
                ", background='" + background + '\'' +
                ", allies='" + allies + '\'' +
                ", ennemis='" + ennemis + '\'' +
                '}';
    }
}
