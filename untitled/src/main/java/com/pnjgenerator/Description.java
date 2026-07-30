package com.pnjgenerator;

public class Description {
    private String apparencesPhysique;
    private String forces;
    private String faiblesses;
    private String background;
    private String contexteApparition;


    public Description(String apparencesPhysique, String forces, String faiblesses, String background, String contexteApparition){
        if(apparencesPhysique==null||apparencesPhysique.isBlank()){
            throw new IllegalArgumentException("L'apparence physique ne peut pas être vide.");
        }
        if (background==null||background.isBlank()){
            throw new IllegalArgumentException("Le background ne peut pas être vide");
        }

        this.apparencesPhysique=apparencesPhysique;
        this.forces=forces;
        this.faiblesses=faiblesses;
        this.background=background;
        this.contexteApparition=contexteApparition;
    }

    public String getBackground(){
        return this.background;
    }

    public String getContexteApparition() {
        return contexteApparition;
    }

    public String getApparencesPhysique() {
        return apparencesPhysique;
    }

    public String getFaiblesses() {
        return faiblesses;
    }

    public String getForces() {
        return forces;
    }
}
