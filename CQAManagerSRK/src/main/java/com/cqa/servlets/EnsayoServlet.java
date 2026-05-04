package com.cqa.servlets;

import com.cqa.dao.EnsayoDAO;
import com.cqa.modelo.Ensayo;
import com.cqa.modelo.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/ensayos")
public class EnsayoServlet extends HttpServlet {

    // GET: muestra la lista y el formulario
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Verificar sesion
        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        EnsayoDAO dao = new EnsayoDAO();
        List<Ensayo> lista = dao.listarTodos();
        request.setAttribute("listaEnsayos", lista);
        request.getRequestDispatcher("/jsp/ensayos.jsp").forward(request, response);
    }

    // POST: procesa el formulario de nuevo ensayo o eliminar
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Verificar sesion
        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String accion = request.getParameter("accion");

        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("idEnsayo"));
            new EnsayoDAO().eliminar(id);

        } else {
            // Obtener usuario de la sesion
            Usuario u = (Usuario) sesion.getAttribute("usuarioLogueado");

            Ensayo e = new Ensayo();
            e.setFecha(request.getParameter("fecha"));
            e.setObservaciones(request.getParameter("observaciones"));
            e.setIdUsuario(u.getIdUsuario());
            e.setIdMaterial(Integer.parseInt(request.getParameter("idMaterial")));
            e.setIdTipoEnsayo(Integer.parseInt(request.getParameter("idTipoEnsayo")));

            new EnsayoDAO().insertar(e);
        }

        response.sendRedirect(request.getContextPath() + "/ensayos");
    }
}