package fr.diginamic.combat;

public class Combat {

    private static final double CHANCE_RECOMPENSE = 0.5;

    private Personnage personnage;
    private Creature creature;

    public Combat(Personnage personnage, Creature creature) {
        this.personnage = personnage;
        this.creature = creature;
    }

    // Déroule le combat tour par tour. Retourne true si le personnage gagne.
    public boolean lancer() {

        System.out.println("Un " + creature.getNom()
                + " apparaît ! (force=" + creature.getForce()
                + ", points de santé=" + creature.getPointsSante() + ")");

        int numeroTour = 1;

        while (personnage.estVivant() && creature.estVivante()) {

            int attaquePersonnage = personnage.calculerAttaque();
            int attaqueCreature = creature.calculerAttaque();

            System.out.println("Tour " + numeroTour
                    + " -> Attaque personnage : " + attaquePersonnage
                    + " | Attaque " + creature.getNom() + " : " + attaqueCreature);

            if (attaquePersonnage > attaqueCreature) {
                int degats = attaquePersonnage - attaqueCreature;
                creature.subirDegats(degats);
                System.out.println("Vous infligez " + degats + " points de dégâts. ("
                        + creature.getNom() + " : " + Math.max(creature.getPointsSante(), 0) + " PV restants)");

            } else if (attaqueCreature > attaquePersonnage) {
                int degats = attaqueCreature - attaquePersonnage;
                personnage.subirDegats(degats);
                System.out.println("Vous subissez " + degats + " points de dégâts. (Vous : "
                        + Math.max(personnage.getPointsSante(), 0) + " PV restants)");

            } else {
                System.out.println("Égalité, aucun dégât ce tour-ci.");
            }

            numeroTour++;
        }

        personnage.decrementerDureeBonus();

        if (personnage.estVivant()) {
            personnage.ajouterScore(creature.getScoreGagne());
            System.out.println("Victoire ! Vous avez vaincu le " + creature.getNom()
                    + ". Nouveau score : " + personnage.getScore());
            attribuerRecompenseEventuelle();
            return true;

        } else {
            System.out.println("Votre personnage est décédé. Il a obtenu le score de "
                    + personnage.getScore() + " points. Veuillez créer un nouveau personnage.");
            return false;
        }
    }

    private void attribuerRecompenseEventuelle() {

        if (Math.random() < CHANCE_RECOMPENSE) {

            int choix = Aleatoire.entre(1, 4);

            switch (choix) {
                case 1:
                    personnage.ajouterPotion(new PotionSoin());
                    System.out.println("Récompense obtenue : une potion de soin !");
                    break;
                case 2:
                    personnage.ajouterPotion(new PotionAttaqueMineure());
                    System.out.println("Récompense obtenue : une potion d'attaque mineure !");
                    break;
                case 3:
                    personnage.ajouterPotion(new PotionAttaqueMajeure());
                    System.out.println("Récompense obtenue : une potion d'attaque majeure !");
                    break;
                case 4:
                    personnage.ajouterScore(5);
                    System.out.println("Récompense obtenue : +5 points de score !");
                    break;
            }
        }
    }
}
