import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de deteccion de errores - MenuDeOpcionesIterativo_v2")
class MenuDeOpcionesIterativo_v2Test {

    @Test
    @DisplayName("BUG-001: Eliminar usuario inexistente no deberia lanzar excepcion")
    void eliminarInexistenteNoDebeLanzarExcepcion() {
        ArrayList<String> usuarios = new ArrayList<>(Arrays.asList("Ana", "Luis"));

        assertDoesNotThrow(() -> MenuDeOpcionesIterativo_v2.eliminarConLogicaOriginal(usuarios, "Pedro"));
        assertEquals(2, usuarios.size());
    }

    @Test
    @DisplayName("BUG-002: Respuesta null en agregar no deberia lanzar NullPointerException")
    void respuestaNullNoDebeLanzarNpe() {
        assertDoesNotThrow(() -> MenuDeOpcionesIterativo_v2.continuarConLogicaOriginal(null));
    }

    @Test
    @DisplayName("BUG-003: Usuario buscado null en actualizar no deberia lanzar NullPointerException")
    void actualizarConUsuarioNullNoDebeLanzarNpe() {
        ArrayList<String> usuarios = new ArrayList<>(Arrays.asList("Ana"));

        assertDoesNotThrow(() ->
                MenuDeOpcionesIterativo_v2.actualizarConLogicaOriginal(usuarios, null, "Maria")
        );
    }

    @Test
    @DisplayName("OK-001: Eliminar usuario existente si lo remueve")
    void eliminarExistenteSiRemueve() {
        ArrayList<String> usuarios = new ArrayList<>(Arrays.asList("Ana", "Luis"));

        MenuDeOpcionesIterativo_v2.eliminarConLogicaOriginal(usuarios, "Ana");

        assertEquals(1, usuarios.size());
        assertFalse(usuarios.contains("Ana"));
    }

    @Test
    @DisplayName("OK-002: Actualizar usuario existente si cambia el valor")
    void actualizarExistenteSiCambiaValor() {
        ArrayList<String> usuarios = new ArrayList<>(Arrays.asList("Ana", "Luis"));

        MenuDeOpcionesIterativo_v2.actualizarConLogicaOriginal(usuarios, "Ana", "Maria");

        assertTrue(usuarios.contains("Maria"));
        assertFalse(usuarios.contains("Ana"));
    }

    @Test
    @DisplayName("OK-003: Respuesta 'si' retorna continuar=true")
    void continuarConSiRetornaTrue() {
        assertTrue(MenuDeOpcionesIterativo_v2.continuarConLogicaOriginal("si"));
    }

    @Test
    @DisplayName("OK-004: Respuesta distinta de 'si' retorna continuar=false")
    void continuarConNoRetornaFalse() {
        assertFalse(MenuDeOpcionesIterativo_v2.continuarConLogicaOriginal("no"));
    }
}
