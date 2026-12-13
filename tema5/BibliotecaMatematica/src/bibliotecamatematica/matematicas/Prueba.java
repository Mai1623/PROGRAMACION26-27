/*
Crea un proyecto Java llamado BibliotecaMatematica.
Organiza las clases en el paquete matematicas.
Crea una clase Operaciones con los siguientes métodos estáticos:
    esPrimo(int numero).
    factorial(int numero).
    potencia(int base, int exponente).
    mayor(int a, int b).
Crea también una clase Conversiones con los siguientes métodos:
    celsiusAFahrenheit(double celsius).
    kilometrosAMillas(double kilometros).
    eurosACentimos(double euros).
Condiciones:
    Los métodos deben ser públicos y estáticos.
    Los métodos deben devolver los resultados.
    Debes utilizar validaciones cuando sea necesario.
Prueba todas las operaciones desde una clase Principal.
Objetivo: crear clases reutilizables y organizarlas mediante paquetes.
*/
package bibliotecamatematica.matematicas;

/**
 *
 * @author mai_n
 */


import java.util.Scanner;

public class Prueba {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // OPERACIONES
        System.out.println("OPERACIONES");
        System.out.println("Introduce un número para comprobar si es primo:");
        int numero = teclado.nextInt();

        System.out.println("¿Es primo? " + Operaciones.esPrimo(numero));
        System.out.println("Introduce un número para calcular su factorial:");
        int factorial = teclado.nextInt();

        System.out.println("El factorial es: " + Operaciones.factorial(factorial));
        System.out.println("Introduce la base:");
        int base = teclado.nextInt();

        System.out.println("Introduce el exponente:");
        int exponente = teclado.nextInt();

        System.out.println("El resultado de la potencia es: " + Operaciones.potencia(base, exponente));


        System.out.println("Introduce el primer número:");
        int a = teclado.nextInt();

        System.out.println("Introduce el segundo número:");
        int b = teclado.nextInt();

        System.out.println("El mayor es: " + Operaciones.mayor(a, b));


        // CONVERSIONES

        System.out.println("CONVERSIONES");
        System.out.println("Introduce los grados Celsius:");
        
        double celsius = teclado.nextDouble();
        System.out.println("Grados Fahrenheit: " + Conversiones.celsiusAFahrenheit(celsius));
        System.out.println("Introduce los kilómetros:");
        
        double kilometros = teclado.nextDouble();
        double millas = Conversiones.kilometrosAMillas(kilometros);

        if (millas == -1) {
            System.out.println("No se permiten kilómetros negativos.");
        } else {
            System.out.println("Millas: " + millas);
        }


        System.out.println("Introduce los euros:");
        double euros = teclado.nextDouble();

        long centimos = Conversiones.eurosACentimos(euros);

        if (centimos == -1) {
            System.out.println("No se permiten euros negativos.");
        } else {
            System.out.println("Céntimos: " + centimos);
        }
    }
}

