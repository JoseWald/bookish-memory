package com.monprojet.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InitDatabase {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/appdb";
        String user = "appuser";
        String password = "apppass";

         String createTableSQL = "CREATE TABLE IF NOT EXISTS utilisateurs (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                "nom VARCHAR(100), " +
                                "mot_de_passe VARCHAR(100))";

        String insertUserSQL = "INSERT INTO utilisateurs (nom, mot_de_passe) " +
                               "VALUES ('jose', 'jose')";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(createTableSQL);
            System.out.println(" Table 'utilisateurs' créée ou déjà existante.");

             stmt.executeUpdate(insertUserSQL);

        } catch (SQLException e) {
            System.out.println(" Erreur SQL : " + e.getMessage());
        }
    }
}
