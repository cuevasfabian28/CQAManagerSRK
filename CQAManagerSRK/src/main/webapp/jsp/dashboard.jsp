<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cqa.modelo.Usuario" %>
<%
    Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
    if (u == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>CQA Manager - Dashboard</title>
</head>
<body>
    <h2>Bienvenido, <%= u.getNombre() %></h2>
    <p>Cargo: <%= u.getCargo() %></p>
    <p>Email: <%= u.getEmail() %></p>
    <hr>
    <h3>Modulos</h3>
    <ul>

    <li><a href="${pageContext.request.contextPath}/ensayos">Laboratorio</a></li>
    <li><a href="${pageContext.request.contextPath}/topografia">Topografia</a></li>
    <li><a href="${pageContext.request.contextPath}/supervision">Supervision</a></li>

    </ul>
    <br>
    <a href="${pageContext.request.contextPath}/logout">Cerrar sesion</a>
</body>
</html>