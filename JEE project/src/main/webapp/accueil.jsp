<%@ page session="true" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%
  String utilisateur = (String) session.getAttribute("utilisateur");
  if (utilisateur == null) {
    response.sendRedirect("login.jsp");
    return;
  }

  List<String> taches = (List<String>) request.getAttribute("taches");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Accueil</title>
  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background: #f0f4f8;
      margin: 0;
      padding: 0;
      display: flex;
      justify-content: center;
      align-items: flex-start;
      min-height: 100vh;
    }

    .container {
      background: white;
      margin-top: 60px;
      padding: 30px;
      border-radius: 12px;
      box-shadow: 0 8px 20px rgba(0,0,0,0.1);
      width: 400px;
    }

    h2 {
      margin-bottom: 10px;
      color: #333;
    }

    .logout {
      text-align: right;
      margin-bottom: 20px;
    }

    .logout a {
      color: #888;
      text-decoration: none;
      font-size: 14px;
    }

    form {
      display: flex;
      gap: 10px;
      margin-bottom: 20px;
    }

    input[type="text"] {
      flex: 1;
      padding: 10px;
      border: 1px solid #ccc;
      border-radius: 6px;
      font-size: 14px;
    }

    button {
      padding: 10px 16px;
      background-color: #4CAF50;
      color: white;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      font-size: 14px;
    }

    ul {
      list-style: none;
      padding: 0;
    }

    li {
      background: #f9f9f9;
      padding: 10px;
      margin-bottom: 8px;
      border-radius: 6px;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .empty {
      color: #aaa;
      font-style: italic;
      text-align: center;
    }
  </style>
</head>
<body>
  <div class="container">
    <div class="logout">
      <a href="LogoutServlet">Déconnexion</a>
    </div>
    <h2>Bienvenue, <%= utilisateur %> </h2>

    <form action="TodoServlet" method="post">
      <input type="text" name="contenu" placeholder="Nouvelle tâche..." required>
      <button type="submit">Ajouter</button>
    </form>

    <ul>
      <% if (taches != null && !taches.isEmpty()) {
           for (String t : taches) { %>
        <li><%= t %></li>
      <%   }
         } else { %>
        <li class="empty">Aucune tâche pour l’instant</li>
      <% } %>
    </ul>
  </div>
</body>
</html>
