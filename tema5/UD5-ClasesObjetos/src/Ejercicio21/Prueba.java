/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio21;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Crear un libro con el primer constructor
        Libro l1 = new Libro("Don Quijote", "Cervantes");

        // Crear otro libro con el segundo constructor
        Libro l2 = new Libro("El Principito", "Antoine", 150);

        // Mostrar información
        l1.mostrarInformacion();
        l2.mostrarInformacion();
    }
}

