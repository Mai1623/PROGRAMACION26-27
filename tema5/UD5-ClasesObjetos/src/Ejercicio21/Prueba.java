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
        Libro l1 = new Libro("Libro 1", "Paco");

        // Crear otro libro con el segundo constructor
        Libro l2 = new Libro("Libro 2", "Eusebio", 250);
        
        Libro l3 = new Libro();

        // Mostrar información
        l1.mostrarInformacion();
        l2.mostrarInformacion();
        l3.mostrarInformacion();
    }
}

