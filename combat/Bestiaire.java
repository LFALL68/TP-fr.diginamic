package fr.diginamic.combat;

public class Bestiaire {

    // Génère une créature aléatoire parmi le bestiaire disponible
    public static Creature genererCreatureAleatoire() {
        int choix = Aleatoire.entre(1, 3);
        switch (choix) {
            case 1:
                return new Loup();
            case 2:
                return new Gobelin();
            default:
                return new Troll();
        }
    }
}
