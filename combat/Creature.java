package fr.diginamic.combat;

public abstract class Creature {

    private String nom;
    private int force;
    private int pointsSante;
    private int scoreGagne;

    protected Creature(String nom, int force, int pointsSante, int scoreGagne) {
        this.nom = nom;
        this.force = force;
        this.pointsSante = pointsSante;
        this.scoreGagne = scoreGagne;
    }

    public String getNom() { return nom; }
    public int getForce() { return force; }
    public int getPointsSante() { return pointsSante; }
    public int getScoreGagne() { return scoreGagne; }

    public boolean estVivante() {
        return pointsSante > 0;
    }

    public void subirDegats(int degats) {
        this.pointsSante -= degats;
    }

    // Attaque = force + nombre aléatoire entre 1 et 10
    public int calculerAttaque() {
        return force + Aleatoire.entre(1, 10);
    }
}