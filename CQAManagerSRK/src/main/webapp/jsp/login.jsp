<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>CQA Manager SRK - Login</title>
</head>
<body>
    <h2>CQA Manager SRK</h2>
    <h3>Iniciar sesion</h3>

    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red;"><%= request.getAttribute("error") %></p>
    <% } %>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <label>Email:</label><br>
        <input type="email" name="email" required><br><br>
        <button type="submit">Ingresar</button>
    </form>
</body>
</html>