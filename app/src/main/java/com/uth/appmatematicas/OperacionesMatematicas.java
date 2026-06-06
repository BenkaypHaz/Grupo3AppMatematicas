package com.uth.appmatematicas;

public class OperacionesMatematicas {

    private double a;
    private double b;
    public OperacionesMatematicas(double a, double b) {
        this.a = a;
        this.b = b;
    }
    public double sumar() {
        return a + b;
    }
    public double restar() {
        return a - b;
    }
    public double multiplicar() {
        return a * b;
    }
    public double dividir() {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }
}