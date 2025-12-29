package models;

public class Manutentionnaire extends Employe {
    protected double nbHeure;  

    // Constructeur sans ID (ajout initial)
    public Manutentionnaire(String nom, int age, String dateEntree, double nbHeure) {
        super(nom, age, dateEntree); // no salaire passed
        this.nbHeure = nbHeure;
    }

    // Constructeur avec ID (utilisé par la base de données)
    public Manutentionnaire(int id, String nom, int age, String dateEntree, double nbHeure) {
        super(id, nom, age, dateEntree); // no salaire passed
        this.nbHeure = nbHeure;
    }

    public double getNbHeure() {
        return nbHeure;
    }

    @Override
    public double calculerSalaire() {
        return nbHeure * 650;
    }
}