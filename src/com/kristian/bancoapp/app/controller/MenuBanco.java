package com.kristian.bancoapp.app.controller;
import com.kristian.bancoapp.app.model.ClaseCuentaBancaria;
import com.kristian.bancoapp.app.model.ClaseTransaccion;
import com.kristian.bancoapp.app.model.ClaseUsuarioBanco;
import com.kristian.bancoapp.app.service.BancoAppService;

import java.util.ArrayList;
import java.util.Scanner;
public class MenuBanco {
    BancoAppService bancoApp;
    private final Scanner leerDatos = new Scanner(System.in);
    public MenuBanco(BancoAppService bancoApp) {
        this.bancoApp = bancoApp;
    }
    public void menu() {
        boolean salir = false;
        while (!salir) {
            System.out.println("BANCO APP\n");
            System.out.println("1. Registrar usuario y crear cuenta");
            System.out.println("2. Realizar deposito");
            System.out.println("3. Realizar retiro");
            System.out.println("4. Realizar Transferencia");
            System.out.println("5. Ver movimientos y saldo");
            System.out.println("6. Salir");
            System.out.println("Ingrese una opción: ");
            String opcion = leerDatos.nextLine();
            int eleccion;
            try {
                eleccion = Integer.parseInt(opcion);
            }catch (Exception e) {
                System.out.println("Error ingrese una opción válida");
                continue;
            }
            switch (eleccion) {
                case 1:
                    System.out.println("CREACIÓN DE USUARIO");
                    Integer cedula = PedirDatos.pedirNumero("Escriba el número de cédula del usuario a crear");
                    if(cedula == null) continue;
                    if (bancoApp.cedulaExiste(cedula)) {
                        System.out.println("Esa cédula ya se encuentra asociada a otra persona");
                        continue;
                    }
                    String nombre = PedirDatos.pedirString("Ingrese el nombre del usuario");
                    if (nombre == null) continue;
                    Integer clave = PedirDatos.pedirNumero("Ingrese la clave, solo deben ser números");
                    if (clave == null) continue;
                    ClaseUsuarioBanco user = bancoApp.crearUsuario(nombre, cedula, clave);
                    System.out.println("Usuario registrado exitosamente");
                    System.out.println("El número de cuenta es: " + user.getCuentaBancaria().getNumeroCuentaBancaria());
                    break;
                case 2:
                    System.out.println("Deposito");
                    Integer numeroCuentaDeposito = PedirDatos.pedirNumero("Ingrese el número de cuenta para depositar: ");
                    if (numeroCuentaDeposito == null) continue;
                    ClaseUsuarioBanco usuarioBuscadoPorCuenta = bancoApp.buscarUsuarioPorCuenta(numeroCuentaDeposito);
                    if (usuarioBuscadoPorCuenta == null){
                        System.out.println("El número ingresado no coincide con ninguna cuenta");
                        continue;
                    }
                    Integer cantidadDineroDeposito = PedirDatos.pedirNumero("Ingrese la cantidad de dinero $: ");
                    if (cantidadDineroDeposito == null) continue;
                    if(!PedirDatos.numeroValido(cantidadDineroDeposito)){
                        System.out.println("Error monto inválido");
                        continue;
                    }
                    ClaseTransaccion deposito = bancoApp.crearDeposito(usuarioBuscadoPorCuenta, cantidadDineroDeposito);
                    System.out.println("Deposito exitoso");
                    System.out.println(deposito);
                    break;
                case 3:
                    System.out.println("Retiro");
                    Integer numeroCuentaRetiro = PedirDatos.pedirNumero("Ingrese el número de cuenta a retirar");
                    if (numeroCuentaRetiro == null) continue;
                    ClaseUsuarioBanco usuarioRetiro = bancoApp.buscarUsuarioPorCuenta(numeroCuentaRetiro);
                    if (usuarioRetiro == null){
                        System.out.println("Error esa cuenta no existe");
                        continue;
                    }
                    Integer claveCuenta = PedirDatos.pedirNumero("Ingrese la clave de la cuenta");
                    if (claveCuenta == null) continue;
                    if(!bancoApp.validarClaveAccesoCuenta(usuarioRetiro, claveCuenta)){
                        System.out.println("Error la clave ingresa es inválida");
                        continue;
                    }
                    int saldoDisponible = bancoApp.retornarSaldoDisponible(usuarioRetiro);
                    System.out.println("Saldo disponible: " + saldoDisponible);
                    Integer pedirMontoRetiro = PedirDatos.pedirNumero("Ingrese la monto del retiro");
                    if (pedirMontoRetiro == null) continue;
                    if(!PedirDatos.numeroValido(pedirMontoRetiro)){
                        System.out.println("Error monto inválido");
                        continue;
                    }
                    if(!bancoApp.montoPermitido(usuarioRetiro, pedirMontoRetiro)){
                        System.out.println("Error el monto ingresado para el retiro es inválido");
                        continue;
                    }
                    ClaseTransaccion retiro = bancoApp.crearRetiro(usuarioRetiro, pedirMontoRetiro);
                    System.out.println("Retiro exitoso");
                    System.out.println(retiro);
                    break;
                case 4:
                    System.out.println("Transferencia");
                    Integer numeroCuentaTransferencia = PedirDatos.pedirNumero("Ingrese el número de cuenta de donde transferirá");
                    if (numeroCuentaTransferencia == null) continue;
                    ClaseUsuarioBanco usuarioTransferencia = bancoApp.buscarUsuarioPorCuenta(numeroCuentaTransferencia);
                    if (usuarioTransferencia == null){
                        System.out.println("Error esa cuenta no existe");
                        continue;
                    }
                    Integer claveCuentaTransferencia = PedirDatos.pedirNumero("Ingrese la clave de la cuenta");
                    if (claveCuentaTransferencia == null) continue;
                    if(!bancoApp.validarClaveAccesoCuenta(usuarioTransferencia, claveCuentaTransferencia)){
                        System.out.println("Error la clave ingresada es inválida");
                        continue;
                    }
                    Integer numeroCuentaDestino = PedirDatos.pedirNumero("Ingrese el número de cuenta a transferir");
                    if (numeroCuentaDestino == null) continue;
                    ClaseUsuarioBanco usuarioDondeTransferir =  bancoApp.buscarUsuarioPorCuenta(numeroCuentaDestino);
                    if (usuarioDondeTransferir == null){
                        System.out.println("Error esa cuenta donde desea transferir no existe");
                        continue;
                    }
                    ClaseCuentaBancaria cuentaUsuarioDondeTransferir = bancoApp.obtenerCuentaBancaria(usuarioDondeTransferir);
                    int saldoEnCuentaTransferencia = bancoApp.retornarSaldoDisponible(usuarioTransferencia);
                    System.out.println("Saldo disponible: " + saldoEnCuentaTransferencia);
                    Integer cantidadDineroTransferencia = PedirDatos.pedirNumero("Ingrese la cantidad de dinero a transferir");
                    if (cantidadDineroTransferencia == null) continue;
                    if(!PedirDatos.numeroValido(cantidadDineroTransferencia)){
                        System.out.println("Error monto inválido");
                        continue;
                    }
                    if(!bancoApp.montoPermitido(usuarioTransferencia, cantidadDineroTransferencia)){
                        System.out.println("No cuentas con el dinero necesario para esta transferencia :)");
                        continue;
                    }
                    ClaseTransaccion transferencia = bancoApp.crearTransferencia(usuarioTransferencia,cantidadDineroTransferencia,cuentaUsuarioDondeTransferir,usuarioDondeTransferir);
                    System.out.println("transferencia exitosa");
                    System.out.println(transferencia);
                    break;
                case 5:
                    System.out.println("Consultas");
                    Integer numeroConsulta = PedirDatos.pedirNumero("Ingrese el número de cuenta a consultar");
                    if (numeroConsulta == null) continue;
                    ClaseUsuarioBanco usuarioConsulta = bancoApp.buscarUsuarioPorCuenta(numeroConsulta);
                    if (usuarioConsulta == null){
                        System.out.println("Error esa cuenta no existe");
                        continue;
                    }
                    Integer claveCuentaConsulta = PedirDatos.pedirNumero("Ingrese la clave de la cuenta");
                    if (claveCuentaConsulta == null) continue;
                    if(!bancoApp.validarClaveAccesoCuenta(usuarioConsulta, claveCuentaConsulta)){
                        System.out.println("Error la clave ingresa es inválida");
                        continue;
                    }
                    int saldoDisponibleConsulta = bancoApp.retornarSaldoDisponible(usuarioConsulta);
                    System.out.println("Saldo disponible: " + saldoDisponibleConsulta);
                    System.out.println("HISTORIAL");
                    ArrayList<ClaseTransaccion> transacciones = bancoApp.traerReporte(usuarioConsulta);
                    for(ClaseTransaccion transaccion : transacciones){
                        System.out.println(transaccion);
                    }
                    break;
                case 6:
                    System.out.println("SALIENDO");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        }
    }

}
