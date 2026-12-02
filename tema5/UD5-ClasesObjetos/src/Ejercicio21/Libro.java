/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio21;

/**
 *
 * @author mai_n
 */


public class Libro {

    // Atributos
    String titulo;
    String autor;
    int numeroPaginas;

    // Constructor 1
    public Libro(String titulo, String autor) {

        this.titulo = titulo;
        this.autor = autor;
        numeroPaginas = 100;
    }

    // Constructor 2
    public Libro(String titulo, String autor, int numeroPaginas) {

        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    // Método para mostrar información
    public void mostrarInformacion() {

        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("-------------------");
    }
}
