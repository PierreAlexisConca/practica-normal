// src/main/java/vallegrade/edu/pe/model/Usuario.java
package vallegrade.edu.pe.model;

public class Usuario {
    public int id;
    public String nombre;
    public String email;
    public String telefono;
    public boolean activo;

    public Usuario(int id, String nombre, String email, String telefono, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.activo = activo;
    }
}