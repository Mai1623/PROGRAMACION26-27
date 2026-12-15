/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio53;

/**
 *
 * @author mai_n
 */


import java.time.LocalDate;

public class Prestamo {

    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private Libro libro;
    private Socio socio;

    // Constructor
    public Prestamo(Libro libro, Socio socio) {
        this.libro = libro;
        this.socio = socio;
        this.fechaDevolucion = null;
    }

    // Realizar préstamo
    public boolean realizarPrestamo() {

        if (libro.estaDisponible()) {

            libro.prestar();
            fechaPrestamo = LocalDate.now();

            return true;

        } else {
            return false;
        }
    }

    // Registrar devolución
    public void registrarDevolucion() {

        fechaDevolucion = LocalDate.now();
        libro.devolver();
    }

    // Getters
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }
}

