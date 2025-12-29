package models;

public abstract class Employe {
    private int id;
    private String nom;
    private int age;
    private String dateEntre;

    public Employe(int id, String nom, int age, String dateEntre) {
        this.id = id;
        this.nom = nom;
        this.age = age;
        this.dateEntre = dateEntre;
    }

    public Employe(String nom, int age, String dateEntre) {
        this.nom = nom;
        this.age = age;
        this.dateEntre = dateEntre;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public int getAge() { return age; }
    public String getDateEntre() { return dateEntre; }

    // --- AJOUT INDISPENSABLE POUR JAVAFX ---
    // Cette méthode permet au TableView de lire la propriété "salaire"
    public double getSalaire() { 
        return calculerSalaire(); 
    }

    public abstract double calculerSalaire();
}