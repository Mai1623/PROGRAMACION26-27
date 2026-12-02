/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio14;

/**
 *
 * @author mai_n
 */

public class Producto {

    // Atributos
    String nombre;
    double precio;
    int stock;

    // Método para mostrar información
    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio + " euros");
        System.out.println("Stock: " + stock);
        System.out.println("-------------------");
    }
}

