package com.monprojet.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnexion {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/appdb";
        String user = "appuser";
        String password = "apppass";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // ← déplacé dans le try
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                if (conn != null) {
                    System.out.println(" Connexion réussie à MySQL !");
                } else {
                    System.out.println(" Connexion échouée.");
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC non trouvé : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erreur JDBC : " + e.getMessage());
        }
    }
}
