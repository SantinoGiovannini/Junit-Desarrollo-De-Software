package org.example.Ejercicio3;

public class Validador {

    /**
     * Procesa un texto. No permite que el texto sea nulo.
     * @param texto El texto a procesar.
     * @throws NullPointerException si el texto es nulo.
     */
    public void procesarTexto(String texto) {
        if (texto == null) {
            throw new NullPointerException("El texto no puede ser nulo.");
        }
        // Aquí iría la lógica para procesar el texto.
        System.out.println("Procesando: " + texto);
    }
}