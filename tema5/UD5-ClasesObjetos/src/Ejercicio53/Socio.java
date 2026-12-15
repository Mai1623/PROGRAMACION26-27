/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio53;

/**
 *
 * @author mai_n
 */



public class Socio {

    private String nombre;
    private int numeroSocio;
    private String dni;

    // Constructor
    public Socio(String nombre, int numeroSocio, String dni) {
        this.nombre = nombre;
        this.numeroSocio = numeroSocio;
        this.dni = dni;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public void setNumeroSocio(int numeroSocio) {
        this.numeroSocio = numeroSocio;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }
}
