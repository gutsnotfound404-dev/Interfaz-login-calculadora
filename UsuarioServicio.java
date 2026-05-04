package Interfaz;

import java.util.ArrayList;
import java.util.List;

public class UsuarioServicio {

    // Lista en memoria que guarda todos los usuarios registrados
    private List<Usuario> usuarios = new ArrayList<>();

    // Registra un nuevo usuario. Retorna false si el nombre ya existe
    public boolean registrar(String nombreUsuario, String contrasena) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                return false; // Ya existe ese usuario
            }
        }
        usuarios.add(new Usuario(nombreUsuario, contrasena));
        return true;
    }

    // Verifica si el usuario y contraseña coinciden
    public boolean iniciarSesion(String nombreUsuario, String contrasena) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)
                    && u.getContrasena().equals(contrasena)) {
                return true;
            }
        }
        return false;
    }
}