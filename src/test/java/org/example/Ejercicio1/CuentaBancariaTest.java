package org.example.Ejercicio1;

// CORRECTO: Solo importaciones de JUnit 5 (jupiter)
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CuentaBancariaTest {

    @Test
    public void testDepositar() {
        CuentaBancaria cuenta = new CuentaBancaria(100.0);
        cuenta.depositar(50.0);
        assertEquals(150.0, cuenta.getSaldo());
    }

    @Test
    public void testRetirarExitoso() {
        CuentaBancaria cuenta = new CuentaBancaria(100.0);
        cuenta.retirar(30.0);
        assertEquals(70.0, cuenta.getSaldo());
    }

    @Test
    public void testRetirarMasDelDisponibleLanzaExcepcion() {
        CuentaBancaria cuenta = new CuentaBancaria(100.0);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cuenta.retirar(150.0);
        });

        assertEquals("Fondos insuficientes.", exception.getMessage());
    }
}