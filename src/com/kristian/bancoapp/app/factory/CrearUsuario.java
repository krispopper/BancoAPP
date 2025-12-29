package com.kristian.bancoapp.app.factory;
import com.kristian.bancoapp.app.model.ClaseCuentaBancaria;
import com.kristian.bancoapp.app.model.ClaseUsuarioBanco;
import com.kristian.bancoapp.app.util.*;
public class CrearUsuario {
    public static ClaseUsuarioBanco crearUsuario(String nombre, int cedula, int clave) {
        int idUsuario = GenerarId.generarId();
        int numeroCuenta = GenerarNumeroCuenta.generarNumero();
        ClaseCuentaBancaria cuenta = new ClaseCuentaBancaria(numeroCuenta);
        ClaseUsuarioBanco usuario = new ClaseUsuarioBanco(nombre, cedula, idUsuario, cuenta, clave);
        return usuario;
    }

}
