<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cqa.modelo.Liberacion, com.cqa.modelo.Usuario, java.util.List" %>
<%
    Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
    if (u == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    List<Liberacion> lista = (List<Liberacion>) request.getAttribute("listaLiberaciones");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Supervision - Liberaciones</title>
</head>
<body>
    <h2>Modulo Supervision</h2>
    <p>Usuario: <%= u.getNombre() %> |
       <a href="${pageContext.request.contextPath}/jsp/dashboard.jsp">Dashboard</a> |
       <a href="${pageContext.request.contextPath}/logout">Cerrar sesion</a>
    </p>
    <hr>

    <h3>Registrar liberacion</h3>
    <form action="${pageContext.request.contextPath}/supervision" method="post">

        <label>Fecha:</label><br>
        <input type="date" name="fecha" required><br><br>

        <label>Estructura:</label><br>
        <select name="idEstructura" required>
            <option value="1">Dique principal</option>
            <option value="2">Muro perimetral</option>
            <option value="3">Zona de deposito A</option>
        </select><br><br>

        <label>Observaciones:</label><br>
        <textarea name="observaciones" rows="3" cols="40"></textarea><br><br>

        <button type="submit">Registrar liberacion</button>
    </form>

    <hr>
    <h3>Liberaciones registradas</h3>
    <table border="1" cellpadding="6">
        <tr>
            <th>ID</th>
            <th>Fecha</th>
            <th>Estructura</th>
            <th>Estado</th>
            <th>Observaciones</th>
            <th>Acciones</th>
        </tr>
        <% if (lista != null) {
               for (Liberacion l : lista) { %>
        <tr>
            <td><%= l.getIdLiberacion() %></td>
            <td><%= l.getFecha() %></td>
            <td>Estructura <%= l.getIdEstructura() %></td>
            <td><%= l.getEstado() %></td>
            <td><%= l.getObservaciones() != null ? l.getObservaciones() : "" %></td>
            <td>
                <% if ("PENDIENTE".equals(l.getEstado())) { %>
                <form action="${pageContext.request.contextPath}/supervision" method="post" style="display:inline">
                    <input type="hidden" name="accion" value="aprobar">
                    <input type="hidden" name="idLiberacion" value="<%= l.getIdLiberacion() %>">
                    <button type="submit">Aprobar</button>
                </form>
                <form action="${pageContext.request.contextPath}/supervision" method="post" style="display:inline">
                    <input type="hidden" name="accion" value="rechazar">
                    <input type="hidden" name="idLiberacion" value="<%= l.getIdLiberacion() %>">
                    <button type="submit">Rechazar</button>
                </form>
                <% } %>
                <form action="${pageContext.request.contextPath}/supervision" method="post" style="display:inline">
                    <input type="hidden" name="accion" value="eliminar">
                    <input type="hidden" name="idLiberacion" value="<%= l.getIdLiberacion() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
        <% } } %>
    </table>
</body>
</html>