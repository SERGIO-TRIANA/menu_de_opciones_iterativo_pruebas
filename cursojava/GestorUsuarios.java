package cursojava;

import java.util.ArrayList;
import java.util.List;

public class GestorUsuarios {
    private List<String> usuarios;

    public GestorUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public GestorUsuarios(List<String> usuariosIniciales) {
        this.usuarios = new ArrayList<>(usuariosIniciales);
    }

    // ═══════════════════════════════════════════
    // AGREGAR USUARIO
    // ═══════════════════════════════════════════
    public String agregar(String usuario) {
        // Validar null
        if (usuario == null) {
            return "ERROR: Usuario no puede ser null";
        }
        // Validar vacío
        if (usuario.trim().isEmpty()) {
            return "ERROR: Usuario no puede estar vacío";
        }
        // Validar duplicado (política: rechazar)
        if (existeUsuario(usuario)) {
            return "ERROR: Usuario ya existe";
        }
        usuarios.add(usuario.trim());
        return "OK: Usuario agregado";
    }

    // ═══════════════════════════════════════════
    // ACTUALIZAR USUARIO
    // ═══════════════════════════════════════════
    public String actualizar(String usuarioActual, String usuarioNuevo) {
        // Validar null en búsqueda
        if (usuarioActual == null) {
            return "ERROR: Usuario a buscar no puede ser null";
        }
        // Validar null en nuevo valor
        if (usuarioNuevo == null) {
            return "ERROR: Nuevo usuario no puede ser null";
        }
        // Validar vacío en nuevo valor
        if (usuarioNuevo.trim().isEmpty()) {
            return "ERROR: Nuevo usuario no puede estar vacío";
        }
        // Validar lista vacía
        if (usuarios.isEmpty()) {
            return "ERROR: No hay usuarios para actualizar";
        }
        // Buscar y actualizar
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarioActual.equalsIgnoreCase(usuarios.get(i))) {
                usuarios.set(i, usuarioNuevo.trim());
                return "OK: Usuario actualizado";
            }
        }
        return "ERROR: Usuario no encontrado";
    }

    // ═══════════════════════════════════════════
    // ELIMINAR USUARIO
    // ═══════════════════════════════════════════
    public String eliminar(String usuario) {
        // Validar null
        if (usuario == null) {
            return "ERROR: Usuario a eliminar no puede ser null";
        }
        // Validar lista vacía
        if (usuarios.isEmpty()) {
            return "ERROR: No hay usuarios para eliminar";
        }
        // Buscar y eliminar (corregido: i < size, no <=)
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuario.equalsIgnoreCase(usuarios.get(i))) {
                usuarios.remove(i);
                return "OK: Usuario eliminado";
            }
        }
        return "ERROR: Usuario no encontrado";
    }

    // ═══════════════════════════════════════════
    // LISTAR USUARIOS
    // ═══════════════════════════════════════════
    public String listar() {
        if (usuarios.isEmpty()) {
            return "No hay usuarios para mostrar";
        }
        return String.join(", ", usuarios);
    }

    // ═══════════════════════════════════════════
    // MÉTODOS AUXILIARES
    // ═══════════════════════════════════════════
    public boolean existeUsuario(String usuario) {
        if (usuario == null) return false;
        return usuarios.stream()
                .anyMatch(u -> u.equalsIgnoreCase(usuario));
    }

    public int getSize() {
        return usuarios.size();
    }

    public List<String> getUsuarios() {
        return new ArrayList<>(usuarios);
    }
}

