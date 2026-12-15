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

public class Profesor {

    private String nombre;
    private String dni;
    private int numeroEmpleado;

    private List<Asignatura> asignaturas;

    // Constructor
    public Profesor(String nombre, String dni, int numeroEmpleado) {
        this.nombre = nombre;
        this.dni = dni;
        this.numeroEmpleado = numeroEmpleado;
        this.asignaturas = new ArrayList<>();
    }

    // Añadir asignatura
    void agregarAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }

    // Quitar asignatura
    void quitarAsignatura(Asignatura asignatura) {
        asignaturas.remove(asignatura);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getNumeroEmpleado() {
        return numeroEmpleado;
    }

    public List<Asignatura> getAsignaturas() {
        return asignaturas;
    }
}
