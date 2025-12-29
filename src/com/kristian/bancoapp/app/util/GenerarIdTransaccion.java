package com.kristian.bancoapp.app.util;

public class GenerarIdTransaccion {
    public static int id = 10000000;

    public static int generarIdTransaccion(){
        id += 1150;
        return id;
    }
}
