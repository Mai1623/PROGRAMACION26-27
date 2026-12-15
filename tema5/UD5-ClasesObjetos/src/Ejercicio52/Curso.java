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

public class Curso {

    // Atributos
    private String nombre;
    private int codigo;
    private int duracionHoras;

    // Constructor
    public Curso(String nombre, int codigo, int duracionHoras) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.duracionHoras = duracionHoras;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }
}

