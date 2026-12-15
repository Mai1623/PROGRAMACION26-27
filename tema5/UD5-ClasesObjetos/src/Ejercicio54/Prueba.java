/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio54;

/**
 *
 * @author mai_n
 */



public class Prueba {

    public static void main(String[] args) {

        // Crear un profesor
        Profesor profesor1 = new Profesor(
            "Carlos", "12345678A", 1
        );

        // Crear dos asignaturas
        Asignatura asignatura1 = new Asignatura(
            "Programacion", "PROG01", 100, profesor1
        );

        Asignatura asignatura2 = new Asignatura(
            "Bases de Datos", "BD01", 80, profesor1
        );

        // Crear un alumno
        Alumno alumno1 = new Alumno(
            "Maria", "87654321B", 100
        );

        // Matricular al alumno en las dos asignaturas
        Matricula matricula1 = alumno1.matricular(asignatura1);
        Matricula matricula2 = alumno1.matricular(asignatura2);

        // Poner notas
        matricula1.ponerNota(8.5);
        matricula2.ponerNota(9);

        // Mostrar información
        System.out.println("ALUMNO: " + alumno1.getNombre());

        System.out.println("PROFESOR: "
            + profesor1.getNombre());

        System.out.println("MATRICULAS:");

        for (Matricula m : alumno1.consultarMatriculas()) {

            System.out.println("Asignatura: "
                + m.getAsignatura().getNombre());

            System.out.println("Fecha: "
                + m.getFechaMatriculacion());

            System.out.println("Nota: " + m.getNota());

            System.out.println("------------------");
        }
    }
}
