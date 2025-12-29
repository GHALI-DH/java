package implimentation;

import java.util.*;
import models.Employe;
import connection.DbConnection;
import java.sql.*;
import models.*;

public class GestionEmployeDb {

    public static void addEmployee(Employe e, String type, double value, boolean risk) {
        String sql = "INSERT INTO Employe (nom, age, date_entree, type_employe, valeur, salaire, a_risque) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, e.getNom());
            stmt.setInt(2, e.getAge());
            stmt.setString(3, e.getDateEntre());
            stmt.setString(4, type);
            stmt.setDouble(5, value);
            stmt.setDouble(6, e.calculerSalaire());
            stmt.setBoolean(7, risk);

            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                e.setId(generatedId);
            }

            System.out.println("Employee added successfully: " + e.getNom() + " (ID: " + e.getId() + ")");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static List<Employe> getAllEmployees() {
        List<Employe> employees = new ArrayList<>();
        String sql = "SELECT * FROM Employe";
        try (Statement stmt = DbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                int age = rs.getInt("age");
                String dateEntree = rs.getString("date_entree");
                String type = rs.getString("type_employe");
                double value = rs.getDouble("valeur");
                boolean risk = rs.getBoolean("a_risque");
                double salaire = rs.getDouble("salaire");

                Employe e = createEmployeFromType(id, nom, age, dateEntree, type, value, risk, salaire);
                employees.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return employees;
    }

    public static void updateEmployee(Employe e, String name, int age, String date, double value, boolean risk) {
        String sql = "UPDATE Employe SET nom=?, age=?, date_entree=?, valeur=?, salaire=?, a_risque=? WHERE id=?";
        
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, date);
            stmt.setDouble(4, value);
            stmt.setDouble(5, e.getSalaire()); 
            stmt.setBoolean(6, risk);
            stmt.setInt(7, e.getId());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Modification réussie en base de données pour l'ID: " + e.getId());
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    public static void deleteEmployee(int id) {
        String sql = "DELETE FROM Employe WHERE id=?";
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0)
                System.out.println("Employee deleted successfully (ID: " + id + ")");
            else
                System.out.println("No employee found with ID: " + id);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static double getAverageSalary() {
        String sql = "SELECT AVG(salaire) AS moyenne FROM Employe";
        try (Statement stmt = DbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next())
                return rs.getDouble("moyenne");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return 0.0;
    }
    private static Employe createEmployeFromType(int id, String nom, int age,
            String dateEntree, String type, double value, boolean risk, double salaire) {

        switch (type.toUpperCase()) {
            case "VENDEUR":
                return new Vendeur(id, nom, age, dateEntree, value); 
            case "REPRESENTANT":
                return new Representant(id, nom, age, dateEntree, value); 
            case "PRODUCTEUR": {
                int unitePro = (int) value;
                return risk
                    ? new TechnArisque(id, nom, age, dateEntree, unitePro)
                    : new Producteur(id, nom, age, dateEntree, unitePro);
            }
            case "MANUTENTIONNAIRE": {
                double nbHeure = value;
                return risk
                    ? new ManutARisque(id, nom, age, dateEntree, nbHeure)
                    : new Manutentionnaire(id, nom, age, dateEntree, nbHeure);
            }
            default:
                throw new IllegalArgumentException("Unknown employee type: " + type);
        }
    }
}   
