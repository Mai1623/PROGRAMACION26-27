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
public class Alumno {

    // atributos
    private String nombre;
    private double nota;
    private int edad;

    // constructor
    public Alumno(String nombre, double nota, int edad) {
        this.nombre = nombre;
        this.nota = nota;
        this.edad = edad;
    }

    // setter para los tres
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    // getter para los tres
    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public int getEdad() {
        return edad;
    }

    // metodos
    public boolean estaAprobado() {
        return nota >= 5;
    }

    // metodo para mostrar la informacion
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);
        System.out.println("Edad: " + edad);

        if (estaAprobado()) {
            System.out.println("Está aprobado");
        } else {
            System.out.println("Está suspenso");
        }
    }
}
