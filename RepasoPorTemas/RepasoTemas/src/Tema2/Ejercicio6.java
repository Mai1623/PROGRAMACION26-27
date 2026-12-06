/*

Clasificación múltiple con for y if - else if - else
Objetivo: Recorrer un arreglo de notas numéricas y clasificar cada una según su rango (Suspenso, Aprobado o Sobresaliente).
Guía paso a paso:
    Declara un arreglo de tipo double[] con varias notas.
    Recorre el arreglo elemento a elemento usando for.
    Emplea la estructura if - else if - else para evaluar cada nota en orden jerárquico.


*/
package Tema2;

/**
 *
 * @author mai_n
 */


import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double nota = 0;

        for (int cont = 0; cont < 5; cont++) {

            System.out.println("Mete la nota " + (cont + 1) + ": ");
            nota = teclado.nextDouble();

            if (nota < 5) {
                System.out.println("Suspenso");
            } else if (nota < 9) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Sobresaliente");
            }
        }

        teclado.close();
    }
}

