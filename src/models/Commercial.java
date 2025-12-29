package models;

public abstract class Commercial extends Employe {
    protected double chiffreAffaire;

    // Constructeur sans ID (ajout initial)
    public Commercial(String nom, int age, String dateEntree, double chiffreAffaire) {
        super(nom, age, dateEntree);
        this.chiffreAffaire = chiffreAffaire;
    }

    // Constructeur avec ID (utilisé par la base de données)
    public Commercial(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree);
        this.chiffreAffaire = chiffreAffaire;
    }

    // Chaque sous-classe définit sa propre règle de salaire
    public abstract double calculerSalaire();
}