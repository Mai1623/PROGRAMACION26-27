/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio5;

/**
 *
 * @author mai_n
 */

public class PropiaClase {

    // ATRIBUTOS
    String titulo;       // Nombre del videojuego.
    String plataforma;   // Consola o plataforma donde se juega.
    int anoLanzamiento;            // Año en el que se lanzó.
    double precio;       // Precio del videojuego.
    boolean disponible; // Indica si está disponible (true o false).

    // METODO 1
    void mostrarInformacion() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Año de lanzamiento: " + anoLanzamiento);
        System.out.println("Precio: " + precio + " euros");
        System.out.println("Disponible: " + disponible);
    }

    // METODO 2
    void cambiarPrecio(double nuevoPrecio) {
        precio = nuevoPrecio;
    }

    // METODO 3
    void marcarDisponible() {
        disponible = true;
    }

    // METODO 4
    void marcarNoDisponible() {
        disponible = false;
    }
}

