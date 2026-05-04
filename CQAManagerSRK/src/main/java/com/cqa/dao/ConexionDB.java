package com.cqa.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL      = "jdbc:mysql://localhost:3306/cqa_manager_srk";
    private static final String USUARIO  = "root";        
    private static final String PASSWORD = "administrador"; 

    public static Connection getConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado: " + e.getMessage());
        }
    }

    
    public static void main(String[] args) {
        try (Connection con = getConexion()) {
            System.out.println("Conexión exitosa a cqa_manager_srk");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}