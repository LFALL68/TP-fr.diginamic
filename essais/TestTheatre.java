package fr.diginamic.essais;

import fr.diginamic.entites.Theatre;

public class TestTheatre {

    public static void main(String[] args) {

        Theatre theatre = new Theatre("Théâtre Des 2 Glands", 100);

        theatre.inscrire(30, 15.0);
        theatre.inscrire(40, 15.0);
        theatre.inscrire(20, 20.0);
        theatre.inscrire(15, 20.0); // Devrait dépasser la capacité (30+40+20+15 = 105 > 100)

        System.out.println("Total clients inscrits : " + theatre.getTotalClients());
        System.out.println("Recette totale : " + theatre.getRecetteTotale());
    }
}