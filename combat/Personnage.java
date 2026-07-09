package fr.diginamic.combat;

import java.util.ArrayList;
import java.util.List;

public class Personnage {

    private int force;
    private int pointsSante;
    private int score;
    private List<Potion> inventaire;

    // Bonus temporaire lié aux potions d'attaque
    private int bonusAttaque;
    private int combatsRestants;

    public Personnage() {
        this.force = Aleatoire.entre(12, 18);
        this.pointsSante = Aleatoire.entre(20, 50);
        this.score = 0;
        this.bonusAttaque = 0;
        this.combatsRestants = 0;

        this.inventaire = new ArrayList<>();
        inventaire.add(new PotionSoin());
        inventaire.add(new PotionAttaqueMineure());
        inventaire.add(new PotionAttaqueMajeure());
    }

    public int getForce() { return force; }
    public int getPointsSante() { return pointsSante; }
    public void setPointsSante(int pointsSante) { this.pointsSante = pointsSante; }
    public int getScore() { return score; }
    public List<Potion> getInventaire() { return inventaire; }

    public boolean estVivant() {
        return pointsSante > 0;
    }

    public void subirDegats(int degats) {
        this.pointsSante -= degats;
    }

    public void ajouterScore(int points) {
        this.score += points;
    }

    public void ajouterPotion(Potion potion) {
        inventaire.add(potion);
    }

    // Attaque = force + bonus des potions + nombre aléatoire entre 1 et 10
    public int calculerAttaque() {
        return force + bonusAttaque + Aleatoire.entre(1, 10);
    }

    public void appliquerBonusAttaque(int bonus, int duree) {
        this.bonusAttaque = bonus;
        this.combatsRestants = duree;
    }

    // Appelée à la fin de chaque combat pour décrémenter la durée du bonus
    public void decrementerDureeBonus() {
        if (combatsRestants > 0) {
            combatsRestants--;
            if (combatsRestants == 0) {
                bonusAttaque = 0;
            }
        }
    }

    public void consommerPotion(int index) {
        if (index < 0 || index >= inventaire.size()) {
            System.out.println("Potion invalide.");
            return;
        }
        Potion potion = inventaire.get(index);
        potion.appliquer(this);
        inventaire.remove(index);
    }

    public void afficherEtat() {
        System.out.println("Force : " + force
                + " | Points de santé : " + pointsSante
                + " | Score : " + score);
    }
}