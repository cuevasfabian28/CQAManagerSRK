<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cqa.modelo.DatoTopografico, com.cqa.modelo.Usuario, java.util.List" %>
<%
    Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
    if (u == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    List<DatoTopografico> lista = (List<DatoTopografico>) request.getAttribute("listaTopografia");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Topografia</title>
</head>
<body>
    <h2>Modulo Topografia</h2>
    <p>Usuario: <%= u.getNombre() %> |
       <a href="${pageContext.request.contextPath}/jsp/dashboard.jsp">Dashboard</a> |
       <a href="${pageContext.request.contextPath}/logout">Cerrar sesion</a>
    </p>
    <hr>

    <h3>Registrar dato topografico</h3>
    <form action="${pageContext.request.contextPath}/topografia" method="post">

        <label>Fecha:</label><br>
        <input type="date" name="fecha" required><br><br>

        <label>Estructura:</label><br>
        <select name="idEstructura" required>
            <option value="1">Dique principal</option>
            <option value="2">Muro perimetral</option>
            <option value="3">Zona de deposito A</option>
        </select><br><br>

        <label>Area (m2):</label><br>
        <input type="number" name="area" step="0.01" required><br><br>

        <label>Volumen (m3):</label><br>
        <input type="number" name="volumen" step="0.01" required><br><br>

        <button type="submit">Registrar</button>
    </form>

    <hr>
    <h3>Datos registrados</h3>
    <table border="1" cellpadding="6">
        <tr>
            <th>ID</th>
            <th>Fecha</th>
            <th>Estructura</th>
            <th>Area m2</th>
            <th>Volumen m3</th>
            <th>Accion</th>
        </tr>
        <% if (lista != null) {
               for (DatoTopografico d : lista) { %>
        <tr>
            <td><%= d.getIdDatoTopografico() %></td>
            <td><%= d.getFecha() %></td>
            <td>Estructura <%= d.getIdEstructura() %></td>
            <td><%= d.getArea() %></td>
            <td><%= d.getVolumen() %></td>
            <td>
                <form action="${pageContext.request.contextPath}/topografia" method="post">
                    <input type="hidden" name="accion" value="eliminar">
                    <input type="hidden" name="idDato" value="<%= d.getIdDatoTopografico() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
        <% } } %>
    </table>
</body>
</html>