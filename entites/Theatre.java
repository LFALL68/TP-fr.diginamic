//Dans cet exercice j'ai choisi de remplir le théatre à sa capacité maximum et de refusés les clients en trop.

package fr.diginamic.entites;

public class Theatre {

    private String nom;
    private int capaciteMax;
    private int totalClients;
    private double recetteTotale;

    public Theatre(String nom, int capaciteMax) {
        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.totalClients = 0;
        this.recetteTotale = 0;
    }

    public String getNom() {
        return nom;
    }

    public int getCapaciteMax() {
        return capaciteMax;
    }

    public int getTotalClients() {
        return totalClients;
    }

    public double getRecetteTotale() {
        return recetteTotale;
    }

    public void inscrire(int nombreClients, double prixPlace) {

        // Calcul du nombre de places encore disponibles
        int placesDisponibles = capaciteMax - totalClients;

        if (placesDisponibles <= 0) {
            // Aucune place disponible : tout le monde est refusé
            System.out.println("Erreur : capacité maximale déjà atteinte, "
                    + nombreClients + " client(s) refusé(s).");
            return;
        }

        if (nombreClients <= placesDisponibles) {
            // Toutes les places demandées sont disponibles
            totalClients += nombreClients;
            recetteTotale += nombreClients * prixPlace;
            System.out.println(nombreClients + " client(s) inscrit(s) avec succès.");

        } else {
            // Pas assez de places : on inscrit seulement jusqu'à la capacité max
            int clientsRefuses = nombreClients - placesDisponibles;

            totalClients += placesDisponibles;
            recetteTotale += placesDisponibles * prixPlace;

            System.out.println(placesDisponibles + " client(s) inscrit(s) (capacité atteinte), "
                    + clientsRefuses + " client(s) refusé(s) par manque de place.");
        }
    }
}