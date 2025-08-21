package com.monprojet.app;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/TodoServlet")
public class TodoServlet extends HttpServlet {
    private String dbPath;

    @Override
    public void init() throws ServletException {
        dbPath = getServletContext().getRealPath("/WEB-INF/data/app.db");
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS taches (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "utilisateur TEXT NOT NULL," +
                         "contenu TEXT NOT NULL," +
                         "date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        } catch (SQLException e) {
            throw new ServletException("Erreur init DB", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String utilisateur = (String) request.getSession().getAttribute("utilisateur");
        String contenu = request.getParameter("contenu");

        if (utilisateur != null && contenu != null && !contenu.trim().isEmpty()) {
            try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
                 PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO taches (utilisateur, contenu) VALUES (?, ?)")) {
                ps.setString(1, utilisateur);
                ps.setString(2, contenu);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new ServletException("Erreur ajout tâche", e);
            }
        }

        response.sendRedirect("TodoServlet"); // 🔁 Redirige vers GET pour recharger les tâches
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String utilisateur = (String) request.getSession().getAttribute("utilisateur");
        List<String> taches = new ArrayList<>();

        if (utilisateur != null) {
            try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
                 PreparedStatement ps = conn.prepareStatement(
                     "SELECT contenu FROM taches WHERE utilisateur = ? ORDER BY date_creation DESC")) {
                ps.setString(1, utilisateur);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    taches.add(rs.getString("contenu"));
                }
            } catch (SQLException e) {
                throw new ServletException("Erreur lecture tâches", e);
            }
        }

        request.setAttribute("taches", taches);
        request.getRequestDispatcher("accueil.jsp").forward(request, response);
    }
}
