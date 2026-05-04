package com.cqa.dao;

import com.cqa.modelo.Liberacion;
import java.sql.*;
import java.util.*;

public class LiberacionDAO {

    public List<Liberacion> listarTodos() {
        List<Liberacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM liberacion ORDER BY fecha DESC";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Liberacion(
                    rs.getInt("id_liberacion"),
                    rs.getString("fecha"),
                    rs.getString("estado"),
                    rs.getString("observaciones"),
                    rs.getInt("id_estructura"),
                    rs.getInt("id_usuario")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error LiberacionDAO listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar(Liberacion l) {
        String sql = "INSERT INTO liberacion (fecha, estado, observaciones, id_estructura, id_usuario) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, l.getFecha());
            ps.setString(2, l.getEstado());
            ps.setString(3, l.getObservaciones());
            ps.setInt(4, l.getIdEstructura());
            ps.setInt(5, l.getIdUsuario());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error LiberacionDAO insertar: " + e.getMessage());
            return false;
        }
    }

    public boolean cambiarEstado(int id, String nuevoEstado) {
        String sql = "UPDATE liberacion SET estado = ? WHERE id_liberacion = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error LiberacionDAO cambiarEstado: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM liberacion WHERE id_liberacion = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error LiberacionDAO eliminar: " + e.getMessage());
            return false;
        }
    }
}