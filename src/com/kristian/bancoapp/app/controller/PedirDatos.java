package com.kristian.bancoapp.app.controller;
import java.util.Scanner;
public class PedirDatos {
    private final static Scanner leerDatos = new Scanner(System.in);
    public static Integer pedirNumero(String mensaje){
        while(true) {
            System.out.println(mensaje + " (Escriba 'salir' para cancelar)");
            String dato = leerDatos.nextLine().trim();
            if (dato.equalsIgnoreCase("salir")) {
                return null;
            } else {
                try {
                    return (Integer.parseInt(dato));
                }catch(Exception e){
                    System.out.println("Error solo se permiten números");
                }
            }
        }
    }
    public static String pedirString(String mensaje) {
        while(true) {
            System.out.print(mensaje + " (Escriba 'salir' para cancelar): ");
            String dato = leerDatos.nextLine().trim();

            if (dato.equalsIgnoreCase("salir")) {
                return null; // usuario cancela
            }

            if (!dato.isEmpty()) {
                return dato; // String válido
            } else {
                System.out.println("Error: no puede estar vacío.");
            }
        }
    }
    public static boolean numeroValido(Integer numeroMayorCero){
        return numeroMayorCero > 0;
    }
}
