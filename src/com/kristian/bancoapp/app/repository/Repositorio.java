package com.kristian.bancoapp.app.repository;

import com.kristian.bancoapp.app.model.ClaseCuentaBancaria;
import com.kristian.bancoapp.app.model.ClaseTransaccion;
import com.kristian.bancoapp.app.model.ClaseUsuarioBanco;

import java.util.ArrayList;

public class Repositorio {
    private ArrayList<ClaseUsuarioBanco> usuarios;
    public Repositorio() {
        this.usuarios = new ArrayList<ClaseUsuarioBanco>();
    }

    public ClaseUsuarioBanco buscarPorCedula(Integer documento) {
        for (ClaseUsuarioBanco usuario : usuarios) {
            if(usuario.getCedula() == documento){
                return usuario;
            }
        }return null;
    }
    public void guardarUsuario(ClaseUsuarioBanco usuario) {
        usuarios.add(usuario);
    }
    public ClaseUsuarioBanco buscarUsuarioPorCuenta(Integer cuenta) {
        for(ClaseUsuarioBanco usuario : usuarios){
            if(usuario.getCuentaBancaria().getNumeroCuentaBancaria() == cuenta){
                return usuario;
            }
        }return null;
    }
    public void guardarDepositoEnUsuario(ClaseUsuarioBanco usuario, ClaseTransaccion transaccion) {
        usuario.getCuentaBancaria().agregarDeposito(transaccion);
    }
    public void guardarRetiroEnUsuario(ClaseUsuarioBanco usuario, ClaseTransaccion transaccion) {
        usuario.getCuentaBancaria().agregarRetiro(transaccion);
    }
    public void guardarTransferenciaEnAmbosUser(ClaseUsuarioBanco inicio, ClaseUsuarioBanco destino, ClaseTransaccion transaccionQuienLaHizo, ClaseTransaccion TransaccionQuienRecibe) {
        destino.getCuentaBancaria().agregarDeposito(TransaccionQuienRecibe);
        inicio.getCuentaBancaria().agregarRetiro(transaccionQuienLaHizo);
    }

}
