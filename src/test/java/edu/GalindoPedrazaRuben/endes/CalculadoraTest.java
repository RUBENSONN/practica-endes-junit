package edu.GalindoPedrazaRuben.endes;

/**
 * Clase que proporciona operaciones aritméticas básicas.
 * Parte de la práctica de Entornos de Desarrollo.
 *
 * @author Tu Nombre
 */
public class Calculadora {

    /**
     * Suma dos números enteros.
     * @param a Primer sumando.
     * @param b Segundo sumando.
     * @return La suma de a y b.
     */
    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide dos números.
     * @throws IllegalArgumentException si el divisor es cero.
     */
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        return a / b;
    }
}
