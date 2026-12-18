/**
 *
 * @author Maitane Navarro
 */


package ClinicaVeterinaria.modelo;

import ClinicaVeterinaria.modelo.TipoAnimal;
import ClinicaVeterinaria.modelo.Veterinario;
import ClinicaVeterinaria.modelo.Consulta;

public class Mascota {
    //atributos
    private String nombre = null;
    private int edad = 0;
    private double peso = 0;
    private TipoAnimal tipo;
    private TipoAnimal TipoAnimal;

    // constructor
    public Mascota(String nombre, int edad, double peso, TipoAnimal tipo){
        this.nombre=nombre;
        this.edad=edad;
        this.peso=peso;
        this.tipo=tipo;
    }
    
    public Mascota(String nombre, TipoAnimal tipo){
        this.nombre=nombre;
        this.tipo=TipoAnimal;
    }
    
    // getter y setter
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        if (nombre != null){
            System.out.println("Esta sin nombre");
        }
    }
    public void mostrarInformacion(){
        System.out.println("Nombre" + nombre);
        System.out.println("Edad" + edad);
        System.out.println("Peso" + peso);
        System.out.println("Tipo" + tipo);
                                
    }
}
