/**
 *
 * @author Maitane Navarro
 */


package ClinicaVeterinaria.modelo;


public enum TipoAnimal {
    PERRO (35.0), 
    GATO (30.0),
    AVE (25.0), 
    EXOTICO (45.0);
    
 
    private double tarifaBase ;
    
    // constructor privado
    private TipoAnimal(double tarifaBase){
        this.tarifaBase = tarifaBase;
    }
    

    //getter
    public double getTarifaBase(){
        return tarifaBase;
    }
  
}   





 
