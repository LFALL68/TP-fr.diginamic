package fr.diginamic.combat;

public abstract class Potion {

    private String nom;

    protected Potion(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    // Chaque potion sait comment s'appliquer au personnage
    public abstract void appliquer(Personnage personnage);
}