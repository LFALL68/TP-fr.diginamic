package fr.diginamic.combat;

public class Loup extends Creature {
    public Loup() {
        super("Loup", Aleatoire.entre(3, 8), Aleatoire.entre(5, 10), 1);
    }
}
