/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio19;

/**
 *
 * @author mai_n
 */

public class Persona {

    // Atributos
    String nombre;
    int edad;

    // Constructor
    public Persona(String nom, int ed) {
        nombre = nom;
        edad = ed;
    }

    // Método para mostrar los datos
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("----------------");
    }
}

