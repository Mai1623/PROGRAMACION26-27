/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio46;

/**
 *
 * @author 06_1DAW
 */

import java.util.Scanner;
public class Ejercicio46 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Elige un numero entre el 1, 2 y 3");
        int num = teclado.nextInt();
        
        ColoresVariados color;
        switch (num) {
            case 1:
                System.out.println("Detenerse");
                break;

            case 2:
                System.out.println("Precaucion");
                break;

            case 3:
                System.out.println("Continuar");
                break;
        }
    }
}
