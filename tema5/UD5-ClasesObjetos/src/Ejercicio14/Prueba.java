/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio14;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Crear tres objetos
        Producto p1 = new Producto();
        Producto p2 = new Producto();
        Producto p3 = new Producto();

        // Asignar valores al primer producto
        p1.nombre = "Ordenador";
        p1.precio = 800;
        p1.stock = 10;

        // Asignar valores al segundo producto
        p2.nombre = "Ratón";
        p2.precio = 20;
        p2.stock = 15;

        // Asignar valores al tercer producto
        p3.nombre = "Teclado";
        p3.precio = 30;
        p3.stock = 8;

        // Mostrar información de los tres
        p1.mostrarInformacion();
        p2.mostrarInformacion();
        p3.mostrarInformacion();

        // Incrementar el stock del segundo producto
        p2.stock = p2.stock + 5;

        // Volver a mostrar el segundo producto
        p2.mostrarInformacion();
    }
}
