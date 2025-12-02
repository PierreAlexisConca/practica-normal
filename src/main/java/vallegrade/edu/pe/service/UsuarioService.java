// src/main/java/vallegrade/edu/pe/service/UsuarioService.java
package vallegrade.edu.pe.service;

import vallegrade.edu.pe.model.Usuario;
import vallegrade.edu.pe.database.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, email, telefono, activo) VALUES (?,?,?,?)";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.nombre);
            ps.setString(2, u.email);
            ps.setString(3, u.telefono);
            ps.setBoolean(4, u.activo);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error insertar: " + e.getMessage());
            return false;
        }
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE activo = true";
        try (Connection con = Conexion.conectar(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("email"), rs.getString("telefono"), rs.getBoolean("activo")));
            }
        } catch (Exception e) {
            System.out.println("Error listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre=?, email=?, telefono=?, activo=? WHERE id=?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.nombre);
            ps.setString(2, u.email);
            ps.setString(3, u.telefono);
            ps.setBoolean(4, u.activo);
            ps.setInt(5, u.id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarFisico(int id) {
        String sql = "DELETE FROM usuarios WHERE id=?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error eliminar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarLogico(int id) {
        String sql = "UPDATE usuarios SET activo=false WHERE id=?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error eliminar lógico: " + e.getMessage());
            return false;
        }
    }
}