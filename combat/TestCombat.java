package fr.diginamic.combat;

import java.util.List;
import java.util.Scanner;

public class TestCombat {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Personnage personnage = null;
        boolean continuer = true;

        while (continuer) {

            afficherMenu();
            int choix = scanner.nextInt();

            switch (choix) {

                case 1:
                    personnage = new Personnage();
                    System.out.println("Personnage créé !");
                    personnage.afficherEtat();
                    break;

                case 2:
                    if (personnage == null) {
                        System.out.println("Veuillez d'abord créer un personnage.");
                    } else if (!personnage.estVivant()) {
                        System.out.println("Votre personnage est décédé. Il a obtenu le score de "
                                + personnage.getScore() + " points. Veuillez créer un nouveau personnage.");
                    } else {
                        Creature creature = Bestiaire.genererCreatureAleatoire();
                        Combat combat = new Combat(personnage, creature);
                        combat.lancer();
                    }
                    break;

                case 4:
                    if (personnage == null) {
                        System.out.println("Veuillez d'abord créer un personnage.");
                    } else {
                        prendrePotion(personnage, scanner);
                    }
                    break;

                case 5:
                    if (personnage == null) {
                        System.out.println("Veuillez d'abord créer un personnage.");
                    } else {
                        System.out.println("Score actuel : " + personnage.getScore());
                    }
                    break;

                case 6:
                    continuer = false;
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
        }

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Créer le personnage");
        System.out.println("2. Combattre une créature");
        System.out.println("4. Prendre une potion");
        System.out.println("5. Afficher le score");
        System.out.println("6. Sortir");
        System.out.print("Votre choix : ");
    }

    private static void prendrePotion(Personnage personnage, Scanner scanner) {

        List<Potion> inventaire = personnage.getInventaire();

        if (inventaire.isEmpty()) {
            System.out.println("Votre inventaire est vide.");
            return;
        }

        System.out.println("Vos potions :");
        for (int i = 0; i < inventaire.size(); i++) {
            System.out.println(i + " - " + inventaire.get(i).getNom());
        }

        System.out.print("Quelle potion voulez-vous consommer ? ");
        int index = scanner.nextInt();
        personnage.consommerPotion(index);
    }
}
