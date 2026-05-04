package com.cqa.dao;

import com.cqa.modelo.Usuario;
import java.sql.*;

public class UsuarioDAO {

    
    public Usuario buscarPorEmail(String email) {
        String sql = "SELECT * FROM usuario WHERE email = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("cargo"),
                    rs.getString("email")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error UsuarioDAO: " + e.getMessage());
        }
        return null;
    }
}