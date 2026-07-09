package fr.diginamic.combat;

public class Gobelin extends Creature {
    public Gobelin() {
        super("Gobelin", Aleatoire.entre(5, 10), Aleatoire.entre(10, 15), 2);
    }
}
