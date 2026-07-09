package fr.diginamic.chaines;

import fr.diginamic.entites.Salarie;

public class ManipulationChaine {

    public static void main(String[] args) {

        String chaine = "Durand;Marcel;2 523.5";

        // 1) charAt : premier caractère
        char premierCaractere = chaine.charAt(0);
        System.out.println("Premier caractère : " + premierCaractere);

        // 2) length : longueur de la chaine
        int longueur = chaine.length();
        System.out.println("Longueur de la chaine : " + longueur);

        // 3) indexOf : index du premier ';'
        int indexPremierPointVirgule = chaine.indexOf(';');
        System.out.println("Index du premier ';' : " + indexPremierPointVirgule);

        // 4) substring + indexOf : extraction du nom
        String nom = chaine.substring(0, indexPremierPointVirgule);
        System.out.println("Nom de famille : " + nom);

        // 5) toUpperCase
        System.out.println("Nom en majuscules : " + nom.toUpperCase());

        // 6) toLowerCase
        System.out.println("Nom en minuscules : " + nom.toLowerCase());

        // 7) split : découpage en tableau
        String[] morceaux = chaine.split(";");
        System.out.println("Tableau obtenu :");
        for (String morceau : morceaux) {
            System.out.println("  - " + morceau);
        }

        // 9) Création d'un Salarie à partir des morceaux
        String nomSalarie = morceaux[0];
        String prenomSalarie = morceaux[1];
        String salaireTexte = morceaux[2].replace(" ", "");
        double salaireSalarie = Double.parseDouble(salaireTexte);

        Salarie salarie = new Salarie(nomSalarie, prenomSalarie, salaireSalarie);
        System.out.println("Salarié créé : " + salarie);
    }
}