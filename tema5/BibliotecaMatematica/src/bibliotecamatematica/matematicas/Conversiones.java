/*
Crea también una clase Conversiones con los siguientes métodos:
    celsiusAFahrenheit(double celsius).
    kilometrosAMillas(double kilometros).
    eurosACentimos(double euros).
 */
package bibliotecamatematica.matematicas;

/**
 *
 * @author mai_n
 */
public class Conversiones {

    // Convertir Celsius a Fahrenheit
    public static double celsiusAFahrenheit(double celsius) {

        return (celsius * 9 / 5) + 32;
    }

    // Convertir kilómetros a millas
    public static double kilometrosAMillas(double kilometros) {

        if (kilometros < 0) {
            return -1;
        }

        return kilometros * 0.621371;
    }

    // Convertir euros a céntimos
    public static long eurosACentimos(double euros) {

        if (euros < 0) {
            return -1;
        }

        return Math.round(euros * 100);
    }
}
