/*

Escribe un algoritmo que a partir de tres calificaciones, calcule la media ponderada (nota1 20%, nota2 50% y nota3 30%), y a partir de la media, indique si el alumno está aprobado o no.

*/
package Tema2;

/**
 *
 * @author mai_n
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Mete la primera nota");
        int calificacion1 = teclado.nextInt();
        
        System.out.println("Mete la segunda nota");
        int calificacion2 = teclado.nextInt();
        
        System.out.println("Mete la tercera nota");
        int calificacion3 = teclado.nextInt();
        
        int promedio = ((calificacion1 + calificacion2 + calificacion3)/3);
        
        System.out.println("La nota media es: " + promedio);
        
        if (promedio > 4.9){
         System.out.println("Aprobado");
        } else {
                System.out.println("Suspendido");
        }
    }
}
