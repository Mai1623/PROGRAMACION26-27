/*
Crea un proyecto Java llamado GestionAcademica.
Organiza las clases en los siguientes paquetes:
gestionacademica
│
├── modelo
│   └── Alumno.java
│
├── utilidades
│   └── CalculadoraNotas.java
│
└── principal
    └── Principal.java
Clase Alumno:
Atributos:
    nombre (String).
    nota (double).
Constructor y métodos:
    Constructor para inicializar los atributos.
    Getters.
    mostrarInformacion().
Clase CalculadoraNotas:
Métodos estáticos:
    esAprobado(double nota): devuelve si una nota es igual o superior a 5.
    calcularMedia(double nota1, double nota2): devuelve la media de dos notas.
Clase Principal:
Crea tres alumnos.
Utiliza los métodos de CalculadoraNotas.
Muestra los datos y si cada alumno ha aprobado.
Objetivo: organizar clases mediante paquetes e importaciones.

*/
package gestionacademica.modelo;

/**
 *
 * @author 06_1DAW
 */

public class Alumno {
    // atributos
    private String nombre;
    private double nota;
    
    // constructor
    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }
    
    // getter
    public String getNombre() {
        return nombre;
    }
    
    public double getNota() {
        return nota;
    }
    
    // mostrar informacion
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);

    }
}
