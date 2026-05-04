package com.cqa.dao;

import com.cqa.modelo.Ensayo;
import java.sql.*;
import java.util.*;

public class EnsayoDAO {

    // Listar todos los ensayos
    public List<Ensayo> listarTodos() {
        List<Ensayo> lista = new ArrayList<>();
        String sql = "SELECT * FROM ensayo ORDER BY fecha DESC";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Ensayo(
                    rs.getInt("id_ensayo"),
                    rs.getString("fecha"),
                    rs.getString("observaciones"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_material"),
                    rs.getInt("id_tipo_ensayo")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error EnsayoDAO listar: " + e.getMessage());
        }
        return lista;
    }

    // Insertar nuevo ensayo
    public boolean insertar(Ensayo e) {
        String sql = "INSERT INTO ensayo (fecha, observaciones, id_usuario, id_material, id_tipo_ensayo) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getFecha());
            ps.setString(2, e.getObservaciones());
            ps.setInt(3, e.getIdUsuario());
            ps.setInt(4, e.getIdMaterial());
            ps.setInt(5, e.getIdTipoEnsayo());
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Error EnsayoDAO insertar: " + ex.getMessage());
            return false;
        }
    }

    // Eliminar ensayo por ID
    public boolean eliminar(int id) {
        String sql = "DELETE FROM ensayo WHERE id_ensayo = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error EnsayoDAO eliminar: " + e.getMessage());
            return false;
        }
    }
}