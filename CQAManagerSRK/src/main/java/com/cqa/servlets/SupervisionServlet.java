package com.cqa.servlets;

import com.cqa.dao.LiberacionDAO;
import com.cqa.modelo.Liberacion;
import com.cqa.modelo.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/supervision")
public class SupervisionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        LiberacionDAO dao = new LiberacionDAO();
        List<Liberacion> lista = dao.listarTodos();
        request.setAttribute("listaLiberaciones", lista);
        request.getRequestDispatcher("/jsp/supervision.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String accion = request.getParameter("accion");
        LiberacionDAO dao = new LiberacionDAO();

        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("idLiberacion"));
            dao.eliminar(id);

        } else if ("aprobar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("idLiberacion"));
            dao.cambiarEstado(id, "APROBADO");

        } else if ("rechazar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("idLiberacion"));
            dao.cambiarEstado(id, "RECHAZADO");

        } else {
            Usuario u = (Usuario) sesion.getAttribute("usuarioLogueado");

            Liberacion l = new Liberacion();
            l.setFecha(request.getParameter("fecha"));
            l.setEstado("PENDIENTE");
            l.setObservaciones(request.getParameter("observaciones"));
            l.setIdEstructura(Integer.parseInt(request.getParameter("idEstructura")));
            l.setIdUsuario(u.getIdUsuario());

            dao.insertar(l);
        }

        response.sendRedirect(request.getContextPath() + "/supervision");
    }
}