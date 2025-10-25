// El paquete debe coincidir con la estructura de carpetas
package org.example.Ejercicio2;

// ÚNICAMENTE importaciones de JUnit 5
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConversorTemperaturaTest {

    @Test
    public void testConvertirCeroCelsius() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertirCelsiusAFahrenheit(0.0);
        // 0°C deben ser 32°F
        assertEquals(32.0, resultado);
    }

    @Test
    public void testConvertirCienCelsius() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertirCelsiusAFahrenheit(100.0);
        // 100°C deben ser 212°F
        assertEquals(212.0, resultado);
    }

    @Test
    public void testConvertirTemperaturaNegativa() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertirCelsiusAFahrenheit(-10.0);
        // -10°C deben ser 14°F
        assertEquals(14.0, resultado);
    }
}