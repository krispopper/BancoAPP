package com.kristian.bancoapp.app.service;

import com.kristian.bancoapp.app.model.ClaseCuentaBancaria;
import com.kristian.bancoapp.app.model.ClaseTransaccion;
import com.kristian.bancoapp.app.model.ClaseUsuarioBanco;
import com.kristian.bancoapp.app.model.TipoTransaccion;
import com.kristian.bancoapp.app.repository.Repositorio;
import com.kristian.bancoapp.app.factory.*;
import com.kristian.bancoapp.app.util.*;

import java.util.ArrayList;

public class BancoAppService {
    Repositorio repositorio;
    public BancoAppService(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    public boolean cedulaExiste(Integer cedula) {
        ClaseUsuarioBanco usuarioBuscado = repositorio.buscarPorCedula(cedula);
        return usuarioBuscado != null;
    }
    public ClaseUsuarioBanco crearUsuario(String nombre, int cedula, int clave) {
        ClaseUsuarioBanco usuario = CrearUsuario.crearUsuario(nombre, cedula, clave);
        repositorio.guardarUsuario(usuario);
        return usuario;
    }
    public ClaseUsuarioBanco buscarUsuarioPorCuenta(Integer cuenta) {
        return repositorio.buscarUsuarioPorCuenta(cuenta);
    }
    public ClaseTransaccion crearDeposito(ClaseUsuarioBanco usuario, int monto) {
        int idTransaccion = GenerarIdTransaccion.generarIdTransaccion();
        ClaseTransaccion deposito = new ClaseTransaccion(monto, TipoTransaccion.Deposito, null, idTransaccion, null);
        repositorio.guardarDepositoEnUsuario(usuario, deposito);
        return deposito;
    }

    public boolean validarClaveAccesoCuenta(ClaseUsuarioBanco usuario, int clave) {
        return usuario.getClave() == clave;
    }
    public int retornarSaldoDisponible(ClaseUsuarioBanco usuario) {
        return usuario.getCuentaBancaria().getSaldo();
    }
    public boolean montoPermitido(ClaseUsuarioBanco usuario, int monto){
        return usuario.getCuentaBancaria().getSaldo() >= monto;
    }
    public ClaseTransaccion crearRetiro(ClaseUsuarioBanco usuario, int monto) {
        int idTransaccion = GenerarIdTransaccion.generarIdTransaccion();
        ClaseTransaccion retiro = new ClaseTransaccion(monto, TipoTransaccion.Retiro, null,  idTransaccion , null);
        repositorio.guardarRetiroEnUsuario(usuario, retiro);
        return retiro;
    }
    public ClaseCuentaBancaria obtenerCuentaBancaria(ClaseUsuarioBanco usuario){
        return usuario.getCuentaBancaria();
    }

    public ClaseTransaccion crearTransferencia(ClaseUsuarioBanco usuario, int monto, ClaseCuentaBancaria destinatario, ClaseUsuarioBanco usuarioDestino) {
        int idTransaccion = GenerarIdTransaccion.generarIdTransaccion();
        ClaseTransaccion transferenciaQuienLaHizo = new ClaseTransaccion(monto, TipoTransaccion.Transferencia, destinatario, idTransaccion, null);
        ClaseTransaccion aQuienLeLlega = new ClaseTransaccion(monto, TipoTransaccion.Transferencia, null, idTransaccion, usuario.getCuentaBancaria());
        repositorio.guardarTransferenciaEnAmbosUser(usuario, usuarioDestino, transferenciaQuienLaHizo, aQuienLeLlega);
        return transferenciaQuienLaHizo;
    }
    public ArrayList<ClaseTransaccion> traerReporte(ClaseUsuarioBanco usuario){
        return usuario.getCuentaBancaria().getTransacciones();
    }
}
