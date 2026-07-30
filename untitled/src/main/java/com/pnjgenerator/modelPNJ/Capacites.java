package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Capacites {
    private String nomCapacite;
    private String effetsCapacite;

    @JsonCreator
    public Capacites(
            @JsonProperty("nomCapacite")String nomCapacite,
            @JsonProperty("effetsCapacite")String effetsCapacite){
        this.nomCapacite=nomCapacite;
        this.effetsCapacite=effetsCapacite;
    }

    public String getNomCapacite(){
        return this.nomCapacite;
    }
    public String getEffetsCapacite(){
        return this.effetsCapacite;
    }

    @Override
    public String toString() {
        return "Capacites{" +
                "nomCapacite='" + nomCapacite + '\'' +
                ", effetsCapacite='" + effetsCapacite + '\'' +
                '}';
    }
}
