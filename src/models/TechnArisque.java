package models;

public class TechnArisque extends Producteur implements Arisque {

    // Constructor for employees loaded from DB (with ID)
    public TechnArisque(int id, String nom, int age, String dateEntree, int unitePro) {
        super(id, nom, age, dateEntree, unitePro);
    }

    // Constructor for new employees (no ID yet)
    public TechnArisque(String nom, int age, String dateEntree, int unitePro) {
        super(nom, age, dateEntree, unitePro);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + PRIME_RISQUE;
    }
}