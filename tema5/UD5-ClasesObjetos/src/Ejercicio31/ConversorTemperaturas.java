/*
Crea una clase ConversorTemperaturas que incluya los siguientes métodos estáticos:
    celsiusAFahrenheit(double celsius): convierte grados Celsius a Fahrenheit.
    fahrenheitACelsius(double fahrenheit): convierte grados Fahrenheit a Celsius.
    celsiusAKelvin(double celsius): convierte grados Celsius a Kelvin.
Fórmulas:
F=C95+32
C=(F-32)59
K=C+273.15
En el método main:
    Solicita una temperatura al usuario.
    Muestra su equivalencia en las otras dos unidades.
    Utiliza directamente los métodos estáticos, sin crear objetos de ConversorTemperaturas.
Objetivo: utilizar métodos estáticos para realizar operaciones independientes del estado de
un objeto.

*/
package Ejercicio31;

/**
 *
 * @author Maitane Navarro
 */

public class ConversorTemperaturas {
    // celsiusAFahrenheit
    public static double celsiusAFahrenheit(double celsius){
        return (celsius  * 9 / 5 ) + 32;
    }
    
    // fahrenheitACelsius
    public static double fahrenheitACelsius(double fahrenheit){
        return (fahrenheit - 32) * 5 /9 ;
    }
    
    // celsiusAKelvin
    public static double celsiusAKelvin(double celsius){
        return celsius + 273.15;
    }
}
