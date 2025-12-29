package com.kristian.bancoapp.app.util;

public class GenerarId {
    public static int id = 0;

    public static   int generarId(){
        id++;
        return id;
    }
}
