/*
Crea un programa que utilice las siguientes clases:
    Scanner.
    Random.
    ArrayList.
El programa debe:
    Solicitar al usuario cinco números enteros.
    Almacenarlos en un ArrayList<Integer>.
    Mostrar los números introducidos.
    Generar un número aleatorio entre 1 y 10.
    Comprobar si ese número aparece en la lista.
Organiza las importaciones correctamente:
    import java.util.Scanner;
    import java.util.Random;
    import java.util.ArrayList;
Objetivo: utilizar clases de la biblioteca estándar de Java.
 */
package Ejercicio41;

/**
 *
 * @author mai_n
 */

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;


public class Ejercicio41 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

        // Crear un ArrayList para guardar los números
        ArrayList<Integer> numeros = new ArrayList<>();

        // Pedir cinco numeros al usuario
        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce un numero: ");
            int numero = teclado.nextInt();

            numeros.add(numero);
        }

        // Mostrar los numeros introducidos
        System.out.println("Los numeros son: ");
        System.out.println(numeros);

        // Crear un objeto Random
        Random aleatorio = new Random();

        // Generar un numero entre 1 y 10
        int numeroRandom = aleatorio.nextInt(10) + 1;

        System.out.println("numeros aleatorio: " + numeroRandom);

        // Comprobar si el número está en la lista
        if (numeros.contains(numeroRandom)) {
            System.out.println("El numeros aleatorio SI aparece en la lista. ");
        } else {
            System.out.println("El numeros aleatorio NO aparece en la lista. ");
        }

    }
}
