/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio53;

/**
 *
 * @author mai_n
 */



public class Libro {

    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponibilidad;

    // Constructor
    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponibilidad = true;
    }

    // Método para prestar el libro
    public void prestar() {
        disponibilidad = false;
    }

    // Método para devolver el libro
    public void devolver() {
        disponibilidad = true;
    }

    // Comprobar disponibilidad
    public boolean estaDisponible() {
        return disponibilidad;
    }

    // Getters y setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean getDisponibilidad() {
        return disponibilidad;
    }
}
