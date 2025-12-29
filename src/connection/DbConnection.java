package connection;

import java.sql.DriverManager; 
import java.sql.Connection;
import java.sql.SQLException;

public class DbConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/dbjava";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion à MySQL réussie !");
            return connection;
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

