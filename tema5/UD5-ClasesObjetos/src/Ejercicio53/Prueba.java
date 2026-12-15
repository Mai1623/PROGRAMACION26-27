/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio53;

/**
 *
 * @author mai_n
 */


public class Prueba {

    public static void main(String[] args) {

        // Crear un libro
        Libro libro1 = new Libro(
            "El Quijote",
            "Miguel de Cervantes",
            "123456"
        );

        // Crear un socio
        Socio socio1 = new Socio(
            "María",
            1,
            "12345678A"
        );

        // Crear un préstamo
        Prestamo prestamo1 = new Prestamo(libro1, socio1);

        // Realizar el préstamo
        if (prestamo1.realizarPrestamo()) {

            System.out.println("Préstamo realizado correctamente");
            System.out.println("Socio: " + socio1.getNombre());
            System.out.println("Libro: " + libro1.getTitulo());
            System.out.println("Fecha: " + prestamo1.getFechaPrestamo());

        } else {

            System.out.println("El libro no está disponible");
        }

        // Registrar devolución
        prestamo1.registrarDevolucion();

        System.out.println("Libro devuelto correctamente");
        System.out.println("Fecha devolución: "
            + prestamo1.getFechaDevolucion());
    }
}
