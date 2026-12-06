/*

Menú interactivo con do-while e if-else
Objetivo: Ejecutar un menú de opciones garantizando que se muestre al menos una
vez con do-while, evaluando la opción elegida mediante if-else.
Guía paso a paso:
    Usa la estructura do { ... } while (opcion != 3);.
    Dentro del bloque do, muestra las opciones por consola y lee la elección 
    del usuario.
    Evalúa con if-else cada caso para ejecutar la respuesta correspondiente o 
    advertir de un valor no válido.


*/
package Tema2;

/**
 *
 * @author mai_n
 */

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("----- MENU -----");
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar un mensaje");
            System.out.println("3. Salir");
            System.out.println("Elige una opcion:");

            opcion = teclado.nextInt();

            if (opcion == 1) {
                System.out.println("¡Hola! Bienvenido.");

            } else if (opcion == 2) {
                System.out.println("Estas aprendiendo Java.");

            } else if (opcion == 3) {
                System.out.println("Saliendo del programa...");

            } else {
                System.out.println("Opcion no valida.");
            }

        } while (opcion != 3);

    }
}
