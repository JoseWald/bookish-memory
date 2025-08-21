package com.monprojet.app;

import java.io.IOException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom").trim();
        String motdepasse = request.getParameter("motdepasse").trim();

        System.out.println(" Tentative de connexion → nom: '" + nom + "', motdepasse: [masqué]");

        boolean authentifie = false;

        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println(" Driver SQLite chargé");

            String dbPath = getServletContext().getRealPath("/WEB-INF/data/app.db");
            String url = "jdbc:sqlite:" + dbPath;
            System.out.println(" Chemin SQLite utilisé : " + dbPath);


            try (Connection conn = DriverManager.getConnection(url)) {
                System.out.println(" Connexion à SQLite réussie");

                String sql = "SELECT * FROM utilisateurs WHERE nom = ? AND mot_de_passe = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, nom);
                stmt.setString(2, motdepasse);

                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    authentifie = true;
                    System.out.println(" Utilisateur authentifié : " + nom);
                } else {
                    System.out.println(" Identifiants incorrects pour : " + nom);
                }
            }

        } catch (ClassNotFoundException e) {
            System.out.println(" Driver SQLite introuvable : " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(" Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        }

        if (authentifie) {
            request.getSession().setAttribute("utilisateur", nom);
            System.out.println(" Session créée pour : " + nom);
               response.sendRedirect(request.getContextPath() + "/accueil.jsp");
        } else {
            request.setAttribute("erreur", "Identifiants incorrects");
            System.out.println(" Redirection vers test.jsp pour affichage d'erreur");
            request.getRequestDispatcher("test.jsp").forward(request, response);
        }
    }
}
