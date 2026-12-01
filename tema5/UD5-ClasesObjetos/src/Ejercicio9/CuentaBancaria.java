/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio9;

/**
 *
 * @author 06_1DAW
 */

public class CuentaBancaria {

    // Guardan los datos de la cuenta bancaria.

    String titular;          // Nombre del titular de la cuenta.
    String numeroCuenta;     // Número identificador de la cuenta.
    double saldo;             // Dinero disponible en la cuenta.


    // Muestra por pantalla el saldo actual de la cuenta.

    void mostrarSaldo() {
        System.out.println("Saldo actual: " + saldo + " euros");
    }


    // Recibe una cantidad de dinero y la suma al saldo.

    void ingresar(double cantidad) {
        saldo = saldo + cantidad;
    }


    /* 
        Comprueba si hay dinero suficiente.
        Si hay saldo suficiente, resta la cantidad.
        Si no hay dinero suficiente, no realiza la operación.
    */
    
    void retirar(double cantidad) {
        if (tieneSaldo(cantidad)) {
            saldo = saldo - cantidad;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }


    /*    
        Comprueba si existe dinero suficiente para realizar
        una operación.
        Devuelve true si hay saldo suficiente.
        Devuelve false si no hay saldo suficiente.
    */

    boolean tieneSaldo(double cantidad) {
        return saldo >= cantidad;
    }

}
