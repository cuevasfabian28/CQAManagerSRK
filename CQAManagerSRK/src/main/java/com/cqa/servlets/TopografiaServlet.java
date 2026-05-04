package com.cqa.servlets;

import com.cqa.dao.TopografiaDAO;
import com.cqa.modelo.DatoTopografico;
import com.cqa.modelo.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/topografia")
public class TopografiaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion == null || sesion.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        TopografiaDAO dao = new TopografiaDAO();
        List<DatoTopografico> lista = dao.listarTodos();
        request.setAttribute("listaTopografia", lista);
        request.getRequestDispatcher("/jsp/topografia.jsp").forward(request, response);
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

        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("idDato"));
            new TopografiaDAO().eliminar(id);
        } else {
            Usuario u = (Usuario) sesion.getAttribute("usuarioLogueado");

            DatoTopografico d = new DatoTopografico();
            d.setFecha(request.getParameter("fecha"));
            d.setArea(Double.parseDouble(request.getParameter("area")));
            d.setVolumen(Double.parseDouble(request.getParameter("volumen")));
            d.setIdEstructura(Integer.parseInt(request.getParameter("idEstructura")));
            d.setIdUsuario(u.getIdUsuario());

            new TopografiaDAO().insertar(d);
        }

        response.sendRedirect(request.getContextPath() + "/topografia");
    }
}