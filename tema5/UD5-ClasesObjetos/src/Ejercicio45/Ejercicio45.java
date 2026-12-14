/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio45;

/**
 *
 * @author 06_1DAW
 */

public class Ejercicio45 {
    public static void main(String[] args) {
        DiaSemana hoy = DiaSemana.SABADO;
        System.out.println("Día seleccionado: " + hoy);
        
        switch (hoy) {
            case SABADO:
            case DOMINGO:
                System.out.println("Es fin semana");
                break;
            default:
                System.out.println("Es día laborable");
        }
    }
}
