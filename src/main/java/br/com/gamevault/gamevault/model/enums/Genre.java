package br.com.gamevault.gamevault.model.enums;

public enum Genre {

    ACTION("Action"),
    RPG("RPG"),
    STRATEGY("Strategy"),
    HORROR("Horror"),
    SPORTS("Sports"),
    ADVENTURE("Adventure"),
    SIMULATION("Simulation"),

    FIGHTING("Fighting");

    private final String label;

    Genre(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
