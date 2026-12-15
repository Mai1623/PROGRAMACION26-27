/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio54;

/**
 *
 * @author mai_n
 */


import java.time.LocalDate;

public class Matricula {

    private LocalDate fechaMatriculacion;
    private Double nota;

    private Alumno alumno;
    private Asignatura asignatura;

    // Constructor
    public Matricula(Alumno alumno, Asignatura asignatura) {
        this.alumno = alumno;
        this.asignatura = asignatura;
        this.fechaMatriculacion = null;
        this.nota = null;
    }

    // Registrar fecha de matrícula
    public void registrarMatricula() {
        fechaMatriculacion = LocalDate.now();
    }

    // Poner nota
    public void ponerNota(double nota) {

        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        } else {
            System.out.println("La nota debe estar entre 0 y 10");
        }
    }

    // Getters
    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    public Double getNota() {
        return nota;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }
}
