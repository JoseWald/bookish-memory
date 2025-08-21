<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Erreur de connexion</title></head>
<body>
  <h2>Erreur</h2>
  <p style="color:red;">
    <%= request.getAttribute("erreur") != null ? request.getAttribute("erreur") : "" %>
  </p>
  <a href="login.jsp">↩ Retour à la connexion</a>
</body>
</html>
