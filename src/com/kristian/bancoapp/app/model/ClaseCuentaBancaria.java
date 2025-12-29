package com.kristian.bancoapp.app.model;

import java.util.ArrayList;

public class ClaseCuentaBancaria {
    private final int numeroCuentaBancaria;
    private ArrayList<ClaseTransaccion> transacciones;
    private int saldo;
    public ClaseCuentaBancaria(int numeroCuentaBancaria) {
        this.numeroCuentaBancaria = numeroCuentaBancaria;
        this.transacciones = new ArrayList<>();
        this.saldo = 0;
    }
    public int getSaldo() {
        return saldo;
    }
    public int getNumeroCuentaBancaria() {
        return numeroCuentaBancaria;
    }
    public void agregarDeposito(ClaseTransaccion transaccion) {
        saldo += transaccion.getMonto();
        transacciones.add(transaccion);
    }
    public void agregarRetiro(ClaseTransaccion transaccion) {
        saldo -= transaccion.getMonto();
        transacciones.add(transaccion);
    }
    public ArrayList<ClaseTransaccion> getTransacciones() {
        return transacciones;
    }

}
