
/**
 *
 * @author Maitane Navarro
 */

package ClinicaVeterinaria.modelo;


public class Veterinario {
    //atributos
    private String nombre;
    private String numeroColegiado;
    private static int totalVeterinarios = 0;
    
    // constructor privado
    private Veterinario(String nombre, String numeroColegiado){
        this.nombre = nombre;
        this.numeroColegiado = numeroColegiado;
        totalVeterinarios++;
    }
    

    //getter
    public String getNombre(){
        return nombre;
    }
    public String numeroColegiado(){
        return numeroColegiado;
    }
    
    //metodos
        public void mostrarInformacion(){
        System.out.println("Nombre" + nombre);
        System.out.println("Numero colegiado" + numeroColegiado);
    }
        
        public static int getTotalVeterinarios(int totalVeterinarios){
            return totalVeterinarios;
        }
}
