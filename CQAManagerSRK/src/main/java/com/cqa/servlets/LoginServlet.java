package com.cqa.servlets;

import com.cqa.dao.UsuarioDAO;
import com.cqa.modelo.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // Muestra el formulario de login
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
    }

    // Procesa el formulario de login
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.buscarPorEmail(email);

        if (usuario != null) {
            // Guardar usuario en sesion
            HttpSession sesion = request.getSession();
            sesion.setAttribute("usuarioLogueado", usuario);
            response.sendRedirect(request.getContextPath() + "/jsp/dashboard.jsp");
        } else {
            request.setAttribute("error", "Email no encontrado. Verifique sus datos.");
            request.getRequestDispatcher("/jsp/login.jsp").forward(request, response);
        }
    }
}