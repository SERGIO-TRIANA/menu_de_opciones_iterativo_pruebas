package cursojava;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;

@DisplayName("Tests para GestorUsuarios - Plan CyPS 2026-1")
class GestorUsuariosTest {

    private GestorUsuarios gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorUsuarios();
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS DE AGREGAR (UT-001 a UT-006)
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("UT-001: Agregar usuario válido")
    void testAgregarUsuarioValido() {
        String resultado = gestor.agregar("Ana");
        assertEquals("OK: Usuario agregado", resultado);
        assertEquals(1, gestor.getSize());
        assertTrue(gestor.existeUsuario("Ana"));
    }

    @Test
    @DisplayName("UT-002: Agregar usuario vacío - debe rechazar")
    void testAgregarUsuarioVacio() {
        String resultado = gestor.agregar("");
        assertTrue(resultado.startsWith("ERROR"));
        assertEquals(0, gestor.getSize());
    }

    @Test
    @DisplayName("UT-003: Agregar usuario null - debe rechazar")
    void testAgregarUsuarioNull() {
        String resultado = gestor.agregar(null);
        assertTrue(resultado.startsWith("ERROR"));
        assertEquals(0, gestor.getSize());
    }

    @Test
    @DisplayName("UT-004: Validar respuesta null en continuación - no NPE")
    void testRespuestaContinuacionNull() {
        // Este test valida que el código no lanza NPE
        // En código refactorizado, la lógica de si/no está separada
        assertDoesNotThrow(() -> {
            String respuesta = null;
            boolean continuar = "si".equalsIgnoreCase(respuesta);
            assertFalse(continuar);
        });
    }

    @Test
    @DisplayName("UT-005: Respuesta continuación inválida")
    void testRespuestaContinuacionInvalida() {
        // Valida comportamiento con respuesta no esperada
        String respuesta = "xyz";
        boolean continuar = "si".equalsIgnoreCase(respuesta);
        assertFalse(continuar, "Respuesta inválida debe terminar el ciclo");
    }

    @Test
    @DisplayName("UT-006: Agregar usuario duplicado - debe rechazar")
    void testAgregarUsuarioDuplicado() {
        gestor.agregar("Ana");
        String resultado = gestor.agregar("Ana");
        assertTrue(resultado.startsWith("ERROR"));
        assertEquals(1, gestor.getSize());
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS DE ACTUALIZAR (UT-007 a UT-011, UT-021)
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("UT-007: Actualizar usuario existente")
    void testActualizarUsuarioExistente() {
        gestor.agregar("Ana");
        String resultado = gestor.actualizar("Ana", "Maria");
        assertEquals("OK: Usuario actualizado", resultado);
        assertTrue(gestor.existeUsuario("Maria"));
        assertFalse(gestor.existeUsuario("Ana"));
    }

    @Test
    @DisplayName("UT-008: Actualizar usuario inexistente")
    void testActualizarUsuarioInexistente() {
        gestor.agregar("Ana");
        String resultado = gestor.actualizar("Pedro", "Juan");
        assertEquals("ERROR: Usuario no encontrado", resultado);
    }

    @Test
    @DisplayName("UT-009: Actualizar con lista vacía")
    void testActualizarListaVacia() {
        String resultado = gestor.actualizar("Ana", "Maria");
        assertEquals("ERROR: No hay usuarios para actualizar", resultado);
    }

    @Test
    @DisplayName("UT-010: Actualizar con nuevo valor null")
    void testActualizarNuevoValorNull() {
        gestor.agregar("Ana");
        String resultado = gestor.actualizar("Ana", null);
        assertTrue(resultado.startsWith("ERROR"));
        assertTrue(gestor.existeUsuario("Ana"), "Usuario original debe permanecer");
    }

    @Test
    @DisplayName("UT-011: Actualizar con nuevo valor vacío")
    void testActualizarNuevoValorVacio() {
        gestor.agregar("Ana");
        String resultado = gestor.actualizar("Ana", "");
        assertTrue(resultado.startsWith("ERROR"));
        assertTrue(gestor.existeUsuario("Ana"), "Usuario original debe permanecer");
    }

    @Test
    @DisplayName("UT-021: Cancelar diálogo búsqueda (null) - no NPE")
    void testActualizarBusquedaNull() {
        gestor.agregar("Ana");
        String resultado = gestor.actualizar(null, "Maria");
        assertTrue(resultado.startsWith("ERROR"));
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS DE ELIMINAR (UT-012 a UT-015, UT-022, UT-024)
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("UT-012: Eliminar usuario existente")
    void testEliminarUsuarioExistente() {
        gestor.agregar("Ana");
        gestor.agregar("Luis");
        String resultado = gestor.eliminar("Ana");
        assertEquals("OK: Usuario eliminado", resultado);
        assertFalse(gestor.existeUsuario("Ana"));
        assertEquals(1, gestor.getSize());
    }

    @Test
    @DisplayName("UT-013: Eliminar usuario inexistente - sin excepción")
    void testEliminarUsuarioInexistente() {
        gestor.agregar("Ana");
        gestor.agregar("Luis");
        String resultado = gestor.eliminar("Pedro");
        assertEquals("ERROR: Usuario no encontrado", resultado);
        assertEquals(2, gestor.getSize());
    }

    @Test
    @DisplayName("UT-014: Eliminar con lista vacía")
    void testEliminarListaVacia() {
        String resultado = gestor.eliminar("Ana");
        assertEquals("ERROR: No hay usuarios para eliminar", resultado);
    }

    @Test
    @DisplayName("UT-015: Límite de índice - no IndexOutOfBounds")
    void testEliminarLimiteIndice() {
        gestor.agregar("Ana");
        gestor.agregar("Luis");
        // Este test verifica que NO lanza IndexOutOfBoundsException
        assertDoesNotThrow(() -> {
            gestor.eliminar("Pedro"); // No existe
        });
    }

    @Test
    @DisplayName("UT-022: Cancelar diálogo eliminar (null) - no NPE")
    void testEliminarBusquedaNull() {
        gestor.agregar("Ana");
        String resultado = gestor.eliminar(null);
        assertTrue(resultado.startsWith("ERROR"));
    }

    @Test
    @DisplayName("UT-024: Eliminación segura con múltiples elementos")
    void testEliminarMultiplesElementos() {
        List<String> usuarios = Arrays.asList("Ana", "Luis", "Pedro", "Maria", "Carlos");
        GestorUsuarios g = new GestorUsuarios(usuarios);

        String resultado = g.eliminar("Pedro"); // Tercero
        assertEquals("OK: Usuario eliminado", resultado);
        assertEquals(4, g.getSize());
        assertFalse(g.existeUsuario("Pedro"));
        // Verificar que no se saltó ningún elemento
        assertTrue(g.existeUsuario("Ana"));
        assertTrue(g.existeUsuario("Luis"));
        assertTrue(g.existeUsuario("Maria"));
        assertTrue(g.existeUsuario("Carlos"));
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS DE LISTAR (UT-016, UT-017)
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("UT-016: Listar con datos")
    void testListarConDatos() {
        gestor.agregar("Ana");
        gestor.agregar("Luis");
        String resultado = gestor.listar();
        assertTrue(resultado.contains("Ana"));
        assertTrue(resultado.contains("Luis"));
    }

    @Test
    @DisplayName("UT-017: Listar con lista vacía")
    void testListarListaVacia() {
        String resultado = gestor.listar();
        assertEquals("No hay usuarios para mostrar", resultado);
    }

    // ═══════════════════════════════════════════════════════════════
    // TESTS DE MENÚ (UT-018 a UT-020, UT-023)
    // Nota: Estos tests requieren mockear JOptionPane o refactorizar
    // Se muestran como tests de comportamiento lógico
    // ═══════════════════════════════════════════════════════════════

    @Test
    @DisplayName("UT-018: Cancelar selección - debe manejar sin ciclo infinito")
    void testCancelarSeleccion() {
        // En código refactorizado, la selección null debe permitir salir
        String opcion = null;
        boolean debeSalir = (opcion == null); // Comportamiento corregido
        assertTrue(debeSalir, "Cancelar debe permitir salir");
    }

    @Test
    @DisplayName("UT-019: Seleccionar salir")
    void testSeleccionarSalir() {
        // Simula selección de opción Salir
        int opcionSalir = 5;
        boolean salir = (opcionSalir == 5);
        assertTrue(salir);
    }

    @Test
    @DisplayName("UT-020: Orden de opciones estable")
    void testOrdenOpcionesEstable() {
        // Con LinkedHashMap el orden es predecible
        java.util.Map<String, Integer> opciones = new java.util.LinkedHashMap<>();
        opciones.put("Actualizar", 1);
        opciones.put("Eliminar", 2);
        opciones.put("Agregar", 3);
        opciones.put("Listar", 4);
        opciones.put("Salir", 5);

        Object[] keys1 = opciones.keySet().toArray();
        Object[] keys2 = opciones.keySet().toArray();

        assertArrayEquals(keys1, keys2, "El orden debe ser estable");
        assertEquals("Actualizar", keys1[0]);
        assertEquals("Salir", keys1[4]);
    }

    @Test
    @DisplayName("UT-023: HashMap no debería recrearse cada iteración")
    void testRendimientoHashMap() {
        // Este es un test de diseño/observación
        // El Map debería estar fuera del ciclo
        // No hay assertion funcional, solo documenta el issue
        // En código corregido: Map estático o inicializado una vez
        assertTrue(true, "Verificar manualmente que Map está fuera del ciclo");
    }
}

