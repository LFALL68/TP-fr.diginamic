package fr.diginamic.combat;

public class PotionAttaqueMineure extends Potion {

    public PotionAttaqueMineure() {
        super("Potion d'attaque mineure");
    }

    @Override
    public void appliquer(Personnage personnage) {
        // +3 en attaque, valable 1 seul combat
        personnage.appliquerBonusAttaque(3, 1);
        System.out.println("+3 en attaque pour votre prochain combat.");
    }
}