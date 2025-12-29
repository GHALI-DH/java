package models;

public class Representant extends Commercial {
    public Representant(String nom, int age, String dateEntree, double chiffreAffaire) {
        super(nom, age, dateEntree, chiffreAffaire);
    }

    public Representant(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree, chiffreAffaire);
    }

    @Override
    public double calculerSalaire() {
        return 0.2 * this.chiffreAffaire + 8000;
    }
}