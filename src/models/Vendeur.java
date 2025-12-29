package models;
public class Vendeur extends Commercial {
    public Vendeur(String nom, int age, String dateEntree, double chiffreAffaire) {
        super(nom, age, dateEntree, chiffreAffaire);
    }

    public Vendeur(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree, chiffreAffaire);
    }

    @Override
    public double calculerSalaire() {
        return 0.2 * this.chiffreAffaire + 4000;
    }
}