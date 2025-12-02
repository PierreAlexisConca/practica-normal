// src/main/java/vallegrade/edu/pe/controller/UsuarioController.java
package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.model.Usuario;
import vallegrade.edu.pe.service.UsuarioService;
import java.util.List;

public class UsuarioController {
    private UsuarioService service = new UsuarioService();

    public boolean crear(String nombre, String email, String telefono, boolean activo) {
        return service.insertar(new Usuario(0, nombre, email, telefono, activo));
    }

    public List<Usuario> obtener() {
        return service.listar();
    }

    public boolean editar(int id, String nombre, String email, String telefono, boolean activo) {
        return service.actualizar(new Usuario(id, nombre, email, telefono, activo));
    }

    public boolean borrarFisico(int id) {
        return service.eliminarFisico(id);
    }

    public boolean borrarLogico(int id) {
        return service.eliminarLogico(id);
    }
}