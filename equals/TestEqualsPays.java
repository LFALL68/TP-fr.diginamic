package fr.diginamic.equals;

public class TestEqualsPays {

    public static void main(String[] args) {

        // Deux instances avec les mêmes attributs
        Pays pays1 = new Pays("France", 68000000);
        Pays pays2 = new Pays("France", 68000000);

        // Une instance avec un attribut différent
        Pays pays3 = new Pays("Allemagne", 83000000);

        System.out.println("--- Test avec equals() ---");
        System.out.println("pays1.equals(pays2) [mêmes attributs] : " + pays1.equals(pays2));
        System.out.println("pays1.equals(pays3) [attribut différent] : " + pays1.equals(pays3));

        System.out.println("--- Test avec == ---");
        System.out.println("pays1 == pays2 [mêmes attributs] : " + (pays1 == pays2));
        System.out.println("pays1 == pays3 [attribut différent] : " + (pays1 == pays3));

    }
}
