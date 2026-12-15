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


public class Alumno {

    // Atributos
    private String nombre;
    private String dni;
    private int edad;
    private int curso;

    // Constructor
    public Alumno(String nombre, int edad, int curso, int par2) {
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
        this.curso = curso;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getCurso() {
        return curso;
    }

    public void setCurso(int curso) {
        this.curso = curso;
    }
}
