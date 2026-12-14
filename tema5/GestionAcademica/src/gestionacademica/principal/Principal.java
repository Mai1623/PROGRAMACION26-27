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
Objetivo: organizar clases mediante paquetes e importaciones.*/
package gestionacademica.principal;

import gestionacademica.modelo.Alumno;
import gestionacademica.utilidades.CalculadoraNotas;

/**
 *
 * @author 06_1DAW
 */

public class Principal {
    public static void main(String[] args) {
    
    // creacion de alumnos
    Alumno alum1 = new Alumno("Pepe", 5.5);
    Alumno alum2 = new Alumno("Patxi", 8.3);
    Alumno alum3 = new Alumno("Elias", 10);
    
        // mostrar informacion del alumno 1
        alum1.mostrarInformacion();

        if (CalculadoraNotas.esAprobado(alum1.getNota())) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Suspenso");
        }

        // mostrar información del alumno 2
        alum2.mostrarInformacion();

        if (CalculadoraNotas.esAprobado(alum2.getNota())) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Suspenso");
        }

        // mostrar información del alumno 3
        alum3.mostrarInformacion();

        if (CalculadoraNotas.esAprobado(alum3.getNota())) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Suspenso");
        }
    
    
    }
}
