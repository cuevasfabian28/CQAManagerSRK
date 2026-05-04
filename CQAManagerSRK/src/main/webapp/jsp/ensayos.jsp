<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cqa.modelo.Ensayo, com.cqa.modelo.Usuario, java.util.List" %>
<%
    Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
    if (u == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    List<Ensayo> lista = (List<Ensayo>) request.getAttribute("listaEnsayos");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Laboratorio - Ensayos</title>
</head>
<body>
    <h2>Modulo Laboratorio</h2>
    <p>Usuario: <%= u.getNombre() %> | 
       <a href="${pageContext.request.contextPath}/jsp/dashboard.jsp">Dashboard</a> |
       <a href="${pageContext.request.contextPath}/logout">Cerrar sesion</a>
    </p>
    <hr>

    <h3>Registrar nuevo ensayo</h3>
    <form action="${pageContext.request.contextPath}/ensayos" method="post">
        <label>Fecha:</label><br>
        <input type="date" name="fecha" required><br><br>

        <label>Material:</label><br>
        <select name="idMaterial" required>
            <option value="1">Arcilla compactada</option>
            <option value="2">Grava graduada</option>
        </select><br><br>

        <label>Tipo de ensayo:</label><br>
        <select name="idTipoEnsayo" required>
            <option value="1">Proctor Modificado</option>
            <option value="2">CBR</option>
            <option value="3">Granulometria</option>
        </select><br><br>

        <label>Observaciones:</label><br>
        <textarea name="observaciones" rows="3" cols="40"></textarea><br><br>

        <button type="submit">Registrar ensayo</button>
    </form>

    <hr>
    <h3>Ensayos registrados</h3>
    <table border="1" cellpadding="6">
        <tr>
            <th>ID</th>
            <th>Fecha</th>
            <th>Material</th>
            <th>Tipo ensayo</th>
            <th>Observaciones</th>
            <th>Accion</th>
        </tr>
        <% if (lista != null) {
               for (Ensayo e : lista) { %>
        <tr>
            <td><%= e.getIdEnsayo() %></td>
            <td><%= e.getFecha() %></td>
            <td>Material <%= e.getIdMaterial() %></td>
            <td>Tipo <%= e.getIdTipoEnsayo() %></td>
            <td><%= e.getObservaciones() != null ? e.getObservaciones() : "" %></td>
            <td>
                <form action="${pageContext.request.contextPath}/ensayos" method="post">
                    <input type="hidden" name="accion" value="eliminar">
                    <input type="hidden" name="idEnsayo" value="<%= e.getIdEnsayo() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
        <% } } %>
    </table>
</body>
</html>