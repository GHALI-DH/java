package models;

public class ManutARisque extends Manutentionnaire implements Arisque {

    public ManutARisque(int id, String nom, int age, String dateEntree, double nbHeure) {
        super(id, nom, age, dateEntree, nbHeure);
    }

    public ManutARisque(String nom, int age, String dateEntree, double nbHeure) {
        super(nom, age, dateEntree, nbHeure);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + PRIME_RISQUE;
    }
}