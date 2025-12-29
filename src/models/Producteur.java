
package models;

public class Producteur extends Employe {
    protected int unitePro;  

    // Constructeur sans ID (ajout initial)
    public Producteur(String nom, int age, String dateEntree, int unitePro) {
        super(nom, age, dateEntree); // no salaire passed
        this.unitePro = unitePro;
    }

    // Constructeur avec ID (utilisé par la base de données)
    public Producteur(int id, String nom, int age, String dateEntree, int unitePro) {
        super(id, nom, age, dateEntree); // no salaire passed
        this.unitePro = unitePro;
    }

    public int getUnitePro() {
        return unitePro;
    }

    @Override
    public double calculerSalaire() {
        return unitePro * 5;
    }
}