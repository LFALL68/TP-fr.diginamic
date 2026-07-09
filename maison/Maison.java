package fr.diginamic.maison;

public class Maison {

    private Piece[] pieces;

    public Maison() {
        this.pieces = new Piece[0];
    }

    public void ajouterPiece(Piece piece) {

        if (piece == null) {
            System.out.println("Erreur : impossible d'ajouter une pièce null.");
            return;
        }

        if (piece.getSuperficie() < 0 || piece.getEtage() < 0) {
            System.out.println("Erreur : superficie ou étage négatif, pièce refusée.");
            return;
        }

        Piece[] nouveauTableau = new Piece[pieces.length + 1];
        for (int i = 0; i < pieces.length; i++) {
            nouveauTableau[i] = pieces[i];
        }
        nouveauTableau[pieces.length] = piece;
        this.pieces = nouveauTableau;
    }

    public double superficieTotale() {
        double total = 0;
        for (Piece piece : pieces) {
            total += piece.getSuperficie();
        }
        return total;
    }

    public double superficieEtage(int etage) {
        double total = 0;
        for (Piece piece : pieces) {
            if (piece.getEtage() == etage) {
                total += piece.getSuperficie();
            }
        }
        return total;
    }

    // Superficie globale pour un type de pièce donné (ex : toutes les Chambre)
    public double superficieParType(Class<? extends Piece> type) {
        double total = 0;
        for (Piece piece : pieces) {
            if (piece.getClass().equals(type)) {
                total += piece.getSuperficie();
            }
        }
        return total;
    }

    // Nombre de pièces pour un type donné (ex : nombre de Chambre)
    public int nombrePiecesParType(Class<? extends Piece> type) {
        int total = 0;
        for (Piece piece : pieces) {
            if (piece.getClass().equals(type)) {
                total++;
            }
        }
        return total;
    }
}
