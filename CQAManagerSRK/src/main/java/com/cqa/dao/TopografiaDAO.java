package com.cqa.dao;

import com.cqa.modelo.DatoTopografico;
import java.sql.*;
import java.util.*;

public class TopografiaDAO {

    public List<DatoTopografico> listarTodos() {
        List<DatoTopografico> lista = new ArrayList<>();
        String sql = "SELECT * FROM datos_topograficos ORDER BY fecha DESC";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new DatoTopografico(
                    rs.getInt("id_dato_topografico"),
                    rs.getString("fecha"),
                    rs.getDouble("area"),
                    rs.getDouble("volumen"),
                    rs.getInt("id_estructura"),
                    rs.getInt("id_usuario")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error TopografiaDAO listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar(DatoTopografico d) {
        String sql = "INSERT INTO datos_topograficos (fecha, area, volumen, id_estructura, id_usuario) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getFecha());
            ps.setDouble(2, d.getArea());
            ps.setDouble(3, d.getVolumen());
            ps.setInt(4, d.getIdEstructura());
            ps.setInt(5, d.getIdUsuario());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error TopografiaDAO insertar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM datos_topograficos WHERE id_dato_topografico = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error TopografiaDAO eliminar: " + e.getMessage());
            return false;
        }
    }
}