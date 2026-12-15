/*
Una academia necesita gestionar alumnos y cursos.
Cada alumno tiene:
Nombre.
DNI.
Edad.
Cada curso tiene:
Nombre.
Código.
Duración en horas.
Un alumno puede estar matriculado en un curso. Un curso puede tener varios alumnos.
Tareas:
Identifica las clases necesarias.
Define los atributos de cada clase.
Representa la asociación entre Alumno y Curso.
Indica la multiplicidad en ambos extremos.
Dibuja el diagrama UML.
Implementa las clases en Java.
Para la primera versión, basta con que Alumno tenga una referencia a un objeto Curso. No es necesario implementar todavía una colección de alumnos dentro de Curso.
*/
package Ejercicio52;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Creamos un curso
        Curso curso1 = new Curso("Java", 1,  60);

        // Creamos un alumno matriculado en ese curso
        Alumno alumno1 = new Alumno(
            "María", 12345678, 20, 1 );

        // Mostramos los datos
        System.out.println("Alumno: " + alumno1.getNombre());
        System.out.println("DNI: " + alumno1.getDni());
        System.out.println("Edad: " + alumno1.getEdad());

        System.out.println("Curso: " + alumno1.getCurso().getNombre());

        System.out.println("Código: " + alumno1.getCurso().getCodigo());
    }
}
