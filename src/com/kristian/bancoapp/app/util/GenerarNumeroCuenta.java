package com.kristian.bancoapp.app.util;

public class GenerarNumeroCuenta {
    public static int id = 100000;

    public static int generarNumero(){
        id += 100;
        return id;
    }
}
