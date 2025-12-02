// src/main/java/vallegrade/edu/pe/database/Conexion.java
package vallegrade.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://crud.chrtzh6gakul.us-east-1.rds.amazonaws.com/hackaton";
    private static final String USUARIO = "admin";
    private static final String CONTRASEÑA = "ConcaFlores312007";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    static {
        try {
            Class.forName(DRIVER);
            System.out.println("✓ Driver MySQL cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Error al cargar driver MySQL: " + e.getMessage());
        }
    }

    // Método que usa UsuarioService
    public static Connection conectar() {
        try {
            Connection con = DriverManager.getConnection(URL, USUARIO, CONTRASEÑA);
            System.out.println("✓ Conexión establecida a AWS RDS");
            return con;
        } catch (SQLException e) {
            System.err.println("✗ Error conectando a BD: " + e.getMessage());
            return null;
        }
    }

    // Método alternativo (por si lo necesitas)
    public static Connection obtenerConexion() {
        return conectar();
    }

    public static void cerrarConexion(Connection con) {
        if (con != null) {
            try {
                con.close();
                System.out.println("✓ Conexión cerrada correctamente");
            } catch (SQLException e) {
                System.err.println("✗ Error cerrando conexión: " + e.getMessage());
            }
        }
    }
}