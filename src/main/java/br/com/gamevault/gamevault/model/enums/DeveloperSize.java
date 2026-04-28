package br.com.gamevault.gamevault.model.enums;

public enum DeveloperSize {

    INDIE("Indie"),
    AA("AA"),
    AAA("AAA");

    private final String label;

    DeveloperSize(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
