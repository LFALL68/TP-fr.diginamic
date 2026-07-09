package fr.diginamic.essais;

import fr.diginamic.operations.CalculMoyenne;

public class TestMoyenne {

    public static void main(String[] args) {

        // Test 1 : quelques valeurs simples
        CalculMoyenne moyenne1 = new CalculMoyenne();
        moyenne1.ajout(10);
        moyenne1.ajout(20);
        moyenne1.ajout(30);
        System.out.println("Test 1 - Moyenne attendue : 20.0 | Résultat : " + moyenne1.calcul());

        // Test 2 : d'autres valeurs, avec décimales
        CalculMoyenne moyenne2 = new CalculMoyenne();
        moyenne2.ajout(5.5);
        moyenne2.ajout(8.8);
        moyenne2.ajout(2.2);
        moyenne2.ajout(4.4);
        System.out.println("Test 2 - Moyenne attendue : 5.225 | Résultat : " + moyenne2.calcul());
    }
}