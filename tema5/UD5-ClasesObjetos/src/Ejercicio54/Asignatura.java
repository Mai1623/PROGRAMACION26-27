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

public class Asignatura {

    private String nombre;
    private String codigo;
    private int horas;

    private Profesor profesor;
    private List<Matricula> matriculas;

    // Constructor
    public Asignatura(String nombre, String codigo,
                      int horas, Profesor profesor) {

        this.nombre = nombre;
        this.codigo = codigo;
        this.horas = horas;
        this.matriculas = new ArrayList<>();

        asignarProfesor(profesor);
    }

    // Asignar profesor responsable
    public void asignarProfesor(Profesor profesor) {

        if (this.profesor != null) {
            this.profesor.quitarAsignatura(this);
        }

        this.profesor = profesor;

        if (profesor != null) {
            profesor.agregarAsignatura(this);
        }
    }

    // Añadir matrícula
    void agregarMatricula(Matricula matricula) {
        matriculas.add(matricula);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getHoras() {
        return horas;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public List<Matricula> getMatriculas() {
        return matriculas;
    }
}
