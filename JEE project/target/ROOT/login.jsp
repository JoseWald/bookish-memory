<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Connexion</title>
  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background: linear-gradient(135deg, #74ebd5, #ACB6E5);
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      margin: 0;
    }

    .container {
      background-color: white;
      padding: 40px;
      border-radius: 12px;
      box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
      width: 320px;
      text-align: center;
    }

    h2 {
      margin-bottom: 24px;
      color: #333;
    }

    input[type="text"],
    input[type="password"] {
      width: 100%;
      padding: 10px;
      margin: 10px 0;
      border: 1px solid #ccc;
      border-radius: 6px;
      font-size: 14px;
    }

    input[type="submit"] {
      background-color: #4CAF50;
      color: white;
      padding: 12px;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      width: 100%;
      font-size: 16px;
      transition: background-color 0.3s ease;
    }

    input[type="submit"]:hover {
      background-color: #45a049;
    }

    .error {
      color: #d8000c;
      background-color: #ffdddd;
      padding: 10px;
      border-radius: 6px;
      margin-bottom: 15px;
      animation: shake 0.3s ease-in-out;
    }

    @keyframes shake {
      0% { transform: translateX(0); }
      25% { transform: translateX(-5px); }
      50% { transform: translateX(5px); }
      75% { transform: translateX(-5px); }
      100% { transform: translateX(0); }
    }
  </style>
</head>
<body>
  <div class="container">
    <h2>Connexion</h2>

    <% String erreur = (String) request.getAttribute("erreur");
       if (erreur != null) { %>
       <div class="error"><%= erreur %></div>
    <% } %>

    <form action="LoginServlet" method="post">
      <input type="text" name="nom" placeholder="Nom d'utilisateur"
             value="<%= request.getParameter("nom") != null ? request.getParameter("nom") : "" %>" required>
      <input type="password" name="motdepasse" placeholder="Mot de passe" required>
      <input type="submit" value="Se connecter">
    </form>
  </div>

  <script>
    <% if (request.getAttribute("erreur") != null) { %>
      document.querySelector('input[name="motdepasse"]').focus();
    <% } %>
  </script>
</body>
</html>
