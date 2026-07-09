package fr.diginamic.combat;

import java.util.Random;

public class Aleatoire {

    private static final Random random = new Random();

    // Retourne un entier aléatoire entre min et max (bornes incluses)
    public static int entre(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }
}