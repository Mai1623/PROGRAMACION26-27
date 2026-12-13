/*
Crea una clase Operaciones con los siguientes métodos estáticos:
    esPrimo(int numero).
    factorial(int numero).
    potencia(int base, int exponente).
    mayor(int a, int b).

 */
package bibliotecamatematica.matematicas;

/**
 *
 * @author mai_n
 */
public class Operaciones {

    public static boolean esPrimo(int num) {
        // comprobar numero primo
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    // calcular factorial
    public static long factorial(int numero) {

        if (numero < 0) {
            return -1;
        }
        long resultado = 1;
        for (int i = 1; i <= numero; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }

    // Calcular una potencia
    public static double potencia(int base, int exponente) {

        if (base == 0 && exponente < 0) {
            return Double.NaN;
        }

        return Math.pow(base, exponente);
    }

    // Devolver el mayor de dos números
    public static int mayor(int a, int b) {

        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
}
