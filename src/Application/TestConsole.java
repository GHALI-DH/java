package Application;

import implimentation.GestionEmployeDb;
import models.*;
import connection.DbConnection; 
import java.util.List;

public class TestConsole {
    public static void main(String[] args) {

        // 1. Initialisation de la connexion
        DbConnection.getConnection(); 

        // 2. Création du vendeur (Correction de l'appel souligné dans image_67f9fe)
        // Paramètres : ID, Nom, Age, Date d'entrée, Salaire de base (0), Chiffre d'Affaire
        Vendeur v = new Vendeur(1, "Aicha", 30, "2020-05-10", 50000.0);

        // 3. Insertion via le DAO
        GestionEmployeDb.addEmployee(v, "VENDEUR", 50000.0, false);

        // 4. Affichage du salaire moyen
        double moyenne = GestionEmployeDb.getAverageSalary();
        System.out.println("Salaire Moyen de l'entreprise : " + moyenne + " DH");

        // 5. Récupération et Affichage de la liste
        List<Employe> list = GestionEmployeDb.getAllEmployees();
        for (Employe emp : list) {
            System.out.println(
                "ID: " + emp.getId() + 
                " | Nom: " + emp.getNom() +
                " | Salaire calculé: " + emp.calculerSalaire() + " DH"
            );
        }
    }
}