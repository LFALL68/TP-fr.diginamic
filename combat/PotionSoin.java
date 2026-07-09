package fr.diginamic.combat;

public class PotionSoin extends Potion {

    public PotionSoin() {
        super("Potion de soin");
    }

    @Override
    public void appliquer(Personnage personnage) {
        int soin = Aleatoire.entre(5, 10);
        personnage.setPointsSante(personnage.getPointsSante() + soin);
        System.out.println("Vous récupérez " + soin + " points de santé.");
    }
}