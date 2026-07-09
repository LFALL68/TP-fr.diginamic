package fr.diginamic.combat;

public class Troll extends Creature {
    public Troll() {
        super("Troll", Aleatoire.entre(10, 15), Aleatoire.entre(20, 30), 5);
    }
}
