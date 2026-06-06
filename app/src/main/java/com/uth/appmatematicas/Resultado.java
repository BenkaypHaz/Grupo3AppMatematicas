package com.uth.appmatematicas;

import java.io.Serializable;

public class Resultado implements Serializable {

    private String operacion;
    private double numeroA;
    private double numeroB;
    private double valor;

    public Resultado(String operacion, double numeroA, double numeroB, double valor) {
        this.operacion = operacion;
        this.numeroA = numeroA;
        this.numeroB = numeroB;
        this.valor = valor;
    }
    public String getOperacion() { return operacion; }
    public double getNumeroA() { return numeroA; }
    public double getNumeroB() { return numeroB; }
    public double getValor() { return valor; }
}