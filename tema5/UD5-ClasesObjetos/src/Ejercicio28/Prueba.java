/*
Crea una clase Alumno con los siguientes atributos privados:
nombre (String).
nota (double).
edad (int).
Implementa:
Un constructor.
Getters para los tres atributos.
Setters para nombre, nota y edad.
Un método estaAprobado() que devuelva true si la nota es igual o superior a 5.
Un método mostrarInformacion().
Validaciones:
La nota debe estar comprendida entre 0 y 10.
La edad no puede ser negativa.
El nombre no puede estar vacío.
En main, crea varios alumnos y comprueba los resultados.
*/
package Ejercicio28;

/**
 *
 * @author mai_n
 */



public class Prueba {

    public static void main(String[] args) {

        // crear alumnos
        Alumno alumno1 = new Alumno("Juan", 7.5, 20);
        Alumno alumno2 = new Alumno("Maria", 4, 19);
        Alumno alumno3 = new Alumno("Pedro", 5, 21);

        // mostrar su informacion
        alumno1.mostrarInformacion();
                System.out.println("\n");
        alumno2.mostrarInformacion();
                System.out.println("\n");
        alumno3.mostrarInformacion();

        // probar un setter
        alumno1.setNota(9);
        System.out.println("\n");
        System.out.println("Nueva nota de Juan: " + alumno1.getNota());
    }
}
