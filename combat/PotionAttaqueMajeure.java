package fr.diginamic.combat;

public class PotionAttaqueMajeure extends Potion {

    public PotionAttaqueMajeure() {
        super("Potion d'attaque majeure");
    }

    @Override
    public void appliquer(Personnage personnage) {
        // +5 en attaque, valable 2 combats
        personnage.appliquerBonusAttaque(5, 2);
        System.out.println("+5 en attaque pour vos 2 prochains combats.");
    }
}