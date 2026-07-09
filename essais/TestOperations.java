package fr.diginamic.essais;

import fr.diginamic.operations.Operations;

public class TestOperations {

    public static void main(String[] args) {

        double a = 45;
        double b = 10;

        System.out.println(a + " + " + b + " = " + Operations.calcul(a, b, '+'));
        System.out.println(a + " - " + b + " = " + Operations.calcul(a, b, '-'));
        System.out.println(a + " * " + b + " = " + Operations.calcul(a, b, '*'));
        System.out.println(a + " / " + b + " = " + Operations.calcul(a, b, '/'));
    }
}