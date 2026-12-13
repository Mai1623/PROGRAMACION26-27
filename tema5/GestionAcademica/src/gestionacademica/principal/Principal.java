/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionacademica.principal;

import gestionacademica.modelo.Alumno;
import gestionacademica.utilidades.CalculadoraNotas;

/**
 *
 * @author 06_1DAW
 */

public class Principal {
    public static void main(String[] args) {
    
    // creacion de alumnos
    Alumno alum1 = new Alumno("Pepe", 5.5);
    Alumno alum2 = new Alumno("Patxi", 8.3);
    Alumno alum3 = new Alumno("Elias", 10);
    
        // mostrar informacion del alumno 1
        alum1.mostrarInformacion();

        if (CalculadoraNotas.esAprobado(alum1.getNota())) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Suspenso");
        }

        // mostrar información del alumno 2
        alum2.mostrarInformacion();

        if (CalculadoraNotas.esAprobado(alum2.getNota())) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Suspenso");
        }

        // mostrar información del alumno 3
        alum3.mostrarInformacion();

        if (CalculadoraNotas.esAprobado(alum3.getNota())) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Suspenso");
        }
    
    
    }
}
