package org.example.Ejercicio2;

public class ConversorTemperatura {

    /**
     * Convierte una temperatura de grados Celsius a Fahrenheit.
     * Fórmula: (Celsius * 9/5) + 32
     * @param celsius La temperatura en grados Celsius.
     * @return La temperatura equivalente en grados Fahrenheit.
     */
    public double convertirCelsiusAFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }
}