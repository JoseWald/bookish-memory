package com.monprojet.app;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    private String dbPath;

    @Override
    public void init() throws ServletException {
        dbPath = getServletContext().getRealPath("/WEB-INF/data/app.db");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String utilisateur = (String) request.getSession().getAttribute("utilisateur");
        String id = request.getParameter("id");

        if (utilisateur != null && id != null) {
            try (Connection conn = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
                 PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM taches WHERE id = ? AND utilisateur = ?")) {
                ps.setString(1, id);
                ps.setString(2, utilisateur);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new ServletException("Erreur suppression tâche", e);
            }
        }

        response.sendRedirect("TodoServlet");
    }
}
