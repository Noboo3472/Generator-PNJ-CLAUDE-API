package com.pnjgenerator.modelPNJ;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Equipement {
    private String nameEquipement;
    private String effetsEquipement;
    private String loot;

    @JsonCreator
    public Equipement(
            @JsonProperty("nameEquipement")String nameEquipement,
            @JsonProperty("effetsEquipement")String effetsEquipement,
            @JsonProperty("loot")String loot){
        this.nameEquipement=nameEquipement;
        this.effetsEquipement=effetsEquipement;
        this.loot=loot;
    }

    public String getNameEquipement(){
        return this.nameEquipement;
    }
    public String getEffetsEquipement(){
        return this.effetsEquipement;
    }
    public String getLoot(){
        return this.loot;
    }

    @Override
    public String toString() {
        return "Equipement{" +
                "nameEquipement='" + nameEquipement + '\'' +
                ", effetsEquipement='" + effetsEquipement + '\'' +
                ", loot='" + loot + '\'' +
                '}';
    }
}
