/*

Crea una clase Producto con los siguientes atributos privados:
●	nombre (String).
●	precio (double).
●	stock (int).
Implementa:
1.	Un constructor con los tres parámetros.
2.	Getters para todos los atributos.
3.	Un setter para el nombre.
4.	Un setter para el precio que no permita valores negativos.
5.	Un setter para el stock que no permita valores negativos.
6.	Un método calcularValorStock() que devuelva el valor económico de las unidades disponibles.
En main:
●	Crea tres productos.
●	Modifica el precio y el stock de uno de ellos.
●	Intenta establecer un precio negativo.
●	Muestra el valor del inventario de cada producto.

*/
package Ejercicio26;

/**
 *
 * @author mai_n
 */
public class Producto {
    // atributos
    private String nombre;
    private double precio;
    private int stock;
    
    // constructor con datos productos
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = 0;
        this.stock = 0;
    
    // setter 
}
