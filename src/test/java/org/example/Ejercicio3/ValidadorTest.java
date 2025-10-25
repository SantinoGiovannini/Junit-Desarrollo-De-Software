
package org.example.Ejercicio3;

// ÚNICAMENTE importaciones de JUnit 5
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*; // El * importa todos los métodos de Assertions

public class ValidadorTest {

    @Test
    public void testProcesarTextoConNuloLanzaExcepcion() {
        Validador validador = new Validador();

        // Verificamos que al pasar un valor nulo, se lanza NullPointerException.
        Exception exception = assertThrows(NullPointerException.class, () -> {
            validador.procesarTexto(null);
        });

        // Opcionalmente, podemos verificar el mensaje de la excepción.
        assertEquals("El texto no puede ser nulo.", exception.getMessage());
    }

    @Test
    public void testProcesarTextoConValorValido() {
        Validador validador = new Validador();
        // Esta prueba verifica que NO se lance una excepción con una entrada válida.
        assertDoesNotThrow(() -> {
            validador.procesarTexto("Hola Mundo");
        });
    }
}