/**
 *
 * @author Maitane Navarro
 */


package ClinicaVeterinaria.modelo;


public class Consulta {
    // atributos
    private int idConsulta;
    private Mascota mascota;
    private Veterinario veterinario;
    private boolean urgente = true;
    private static int contadorConsultas;

    public static final double Recargo_Urgencia=15.0;
    private Mascota tarifaBase;
    
    // constructor
    public Consulta(Mascota mascota, Veterinario veterinario,  boolean urgente){
        Consulta.contadorConsultas = 0;
        contadorConsultas++;
        this.idConsulta=idConsulta;
        this.mascota=mascota;
        this.veterinario=veterinario;
        this.urgente=urgente;
    }

    //getter
    public static int getTotalConsulta(){
        return contadorConsultas;
    }
    
    //coste total
    public double calcularCosteTotal(Mascota getTipoAnimal){
        double coste = getTipoAnimal + tarifaBase;
        if (urgente){
            coste = coste + Recargo_Urgencia;
        }
        return coste;
    }
    
    // mostrar informacion
    public void mostrarInformacion(){
        System.out.println("id consulta" + idConsulta);
        System.out.println("Veterinario" + veterinario);
        System.out.println("Urgente" + urgente);
        String calcularCosteTotal = null;
        System.out.println("Coste total");
    }
}
