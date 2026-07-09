package fr.diginamic.equals;

import java.util.Objects;

public class Pays {

    private String nom;
    private int population;

    public Pays(String nom, int population) {
        this.nom = nom;
        this.population = population;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    @Override
    public boolean equals(Object o) {
        // 1) Si c'est exactement la même référence, forcément égal
        if (this == o) return true;

        // 2) Si l'objet comparé est null ou n'est pas un Pays, ce n'est pas égal
        if (o == null || getClass() != o.getClass()) return false;

        // 3) On caste l'objet pour pouvoir comparer ses attributs
        Pays pays = (Pays) o;

        // 4) Comparaison des attributs un par un
        return population == pays.population && Objects.equals(nom, pays.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom, population);
    }

    @Override
    public String toString() {
        return "Pays{nom='" + nom + "', population=" + population + "}";
    }
}