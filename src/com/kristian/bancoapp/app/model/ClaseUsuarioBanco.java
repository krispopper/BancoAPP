package com.kristian.bancoapp.app.model;
import java.util.ArrayList;

public class ClaseUsuarioBanco {
    private final String nombre;
    private final int id;
    private final int cedula;
    private final ClaseCuentaBancaria cuentaBancaria;
    private int clave;

    public ClaseUsuarioBanco(String nombre, int cedula, int id,  ClaseCuentaBancaria cuentaBancaria, int clave) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cuentaBancaria = cuentaBancaria;
        this.id = id;
        this.clave = clave;
    }
    public int getCedula() {
        return cedula;
    }
    public ClaseCuentaBancaria getCuentaBancaria() {
        return cuentaBancaria;
    }
    public int getClave() {
        return clave;
    }
}
