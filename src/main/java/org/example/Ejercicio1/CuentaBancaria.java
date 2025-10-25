package org.example.Ejercicio1;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        }
    }

    public void retirar(double monto) {
        if (monto > this.saldo) {
            // Lanza una excepción si se intenta retirar más dinero del disponible.
            throw new IllegalArgumentException("Fondos insuficientes.");
        }
        if (monto > 0) {
            this.saldo -= monto;
        }
    }
}