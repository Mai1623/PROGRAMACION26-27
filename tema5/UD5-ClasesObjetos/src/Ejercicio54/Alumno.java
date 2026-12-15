/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio54;

/**
 *
 * @author mai_n
 */



import java.util.ArrayList;
import java.util.List;

public class Alumno {

    private String nombre;
    private String dni;
    private int numeroExpediente;

    private List<Matricula> matriculas;

    // Constructor
    public Alumno(String nombre, String dni, int numeroExpediente) {
        this.nombre = nombre;
        this.dni = dni;
        this.numeroExpediente = numeroExpediente;
        this.matriculas = new ArrayList<>();
    }

    // Matricular al alumno en una asignatura
    public Matricula matricular(Asignatura asignatura) {

        // Comprobar si ya está matriculado
        for (Matricula m : matriculas) {
            if (m.getAsignatura().getCodigo()
                    .equals(asignatura.getCodigo())) {
                return null;
            }
        }

        // Crear matrícula
        Matricula nueva = new Matricula(this, asignatura);

        nueva.registrarMatricula();

        matriculas.add(nueva);
        asignatura.agregarMatricula(nueva);

        return nueva;
    }

    // Consultar matrículas
    public List<Matricula> consultarMatriculas() {
        return matriculas;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getNumeroExpediente() {
        return numeroExpediente;
    }
}
