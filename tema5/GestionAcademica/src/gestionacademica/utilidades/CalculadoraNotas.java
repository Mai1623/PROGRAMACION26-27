/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionacademica.utilidades;

/**
 *
 * @author 06_1DAW
 */

public class CalculadoraNotas {
    // recibe la nota y comprueba si es mayor o igul a 5
    public static boolean esAprobado(double nota){
        return nota >=5;
    }
    
    // recibe dos notas, las suma y hace la media y la devuelve
    public static double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) /2;
    }
}
