/*

Acumulador condicional dentro de un bucle for
Objetivo: Sumar únicamente los números múltiplos de 3 que se encuentren entre el 1 y el 30.
Guía paso a paso:
    Declara una variable entera int suma = 0; fuera del bucle para ir guardando el acumulado.
    Recorre con un for los números del 1 al 30.
    Comprueba con if (i % 3 == 0) si el número es múltiplo de 3; si lo es, súmalo a la variable suma.

*/
package Tema2;

/**
 *
 * @author mai_n
 */

public class Ejercicio7 {
    public static void main(String[] args) {
        int suma = 0;
        
        for (int i = 1; i <= 30; i++){
            if (i % 3 == 0){
                suma = suma +i;
                System.out.println("los multiplos son: " + i);
            }
       }
            System.out.println("La suma total es: " + suma);
    }
    
}
