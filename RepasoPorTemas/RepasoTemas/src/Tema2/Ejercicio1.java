/*

Escribe un algoritmo que a partir del año de nacimiento introducido muestre como resultado si esa persona es mayor de edad o no.

*/
package Tema2;

/**
 *
 * @author mai_n
 */

import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
        // abrimos teclado
        Scanner teclado = new Scanner (System.in);
          
        // pedir año nacimiento
        System.out.println("Introduce tu fecha nacimiento: ");
        int nacimiento = teclado.nextInt();
                
        // pedir año actual
        System.out.println("Introduce el año actual: ");
        int actual = teclado.nextInt();
                
        // operacion para sacar edad
        int edad = nacimiento - actual;
          
        // comprobar si es mayor de edad
        if (edad <= 18){
            System.out.println("Eres mayor de edad");
           
        // si no menor de edad
        } else {
            System.out.println("Eres menor de edad");
        }
    }
}
