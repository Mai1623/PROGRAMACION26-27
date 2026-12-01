/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio5;

/**
 *
 * @author mai_n
 */

public class Ejercicio5 {

    // ATRIBUTOS
    String titulo;
    String plataforma;
    int añoLanzamiento;
    double precio;
    boolean disponible;

    // METODO 1
    void mostrarInformacion() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Año de lanzamiento: " + añoLanzamiento);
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
