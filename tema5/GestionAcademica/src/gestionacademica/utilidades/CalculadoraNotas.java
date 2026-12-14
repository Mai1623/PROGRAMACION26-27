/*
Crea un proyecto Java llamado GestionAcademica.
Organiza las clases en los siguientes paquetes:
gestionacademica
│
├── modelo
│   └── Alumno.java
│
├── utilidades
│   └── CalculadoraNotas.java
│
└── principal
    └── Principal.java
Clase Alumno:
Atributos:
    nombre (String).
    nota (double).
Constructor y métodos:
    Constructor para inicializar los atributos.
    Getters.
    mostrarInformacion().
Clase CalculadoraNotas:
Métodos estáticos:
    esAprobado(double nota): devuelve si una nota es igual o superior a 5.
    calcularMedia(double nota1, double nota2): devuelve la media de dos notas.
Clase Principal:
Crea tres alumnos.
Utiliza los métodos de CalculadoraNotas.
Muestra los datos y si cada alumno ha aprobado.
Objetivo: organizar clases mediante paquetes e importaciones.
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
