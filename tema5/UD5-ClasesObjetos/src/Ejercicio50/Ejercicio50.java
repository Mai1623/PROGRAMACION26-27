/*
Observa el siguiente diagrama:
    Producto
    --------------------------------
    - nombre: String
    - precio: double
    - stock: int
    --------------------------------
    + Producto(nombre: String, precio: double, stock: int)
    + getNombre(): String
    + getPrecio(): double
    + vender(cantidad: int): boolean
    + reponer(cantidad: int): void
Responde:
    ¿Cómo se llama la clase?
    ¿Cuántos atributos tiene?
    ¿Qué visibilidad tienen los atributos?
    ¿Cuántos métodos aparecen?
    ¿Cuál es el constructor?
    ¿Qué tipo de dato devuelve vender()?
    ¿Qué parámetros recibe reponer()?
    ¿Qué atributos deberían implementarse como privados en Java?
*/

package Ejercicio50;

/**
 *
 * @author 06_1DAW
 */

1. ¿Cómo se llama la clase?
Producto.

2. ¿Cuántos atributos tiene?
Tiene 3 atributos: nombre, precio y stock.

3. ¿Qué visibilidad tienen los atributos?
Tienen visibilidad privada (-).

4. ¿Cuántos métodos aparecen?
Aparecen 4 métodos, contando el constructor.

5. ¿Cuál es el constructor?
Producto(nombre: String, precio: double, stock: int).

6. ¿Qué tipo de dato devuelve vender()?
Devuelve un valor de tipo boolean (true o false).

7. ¿Qué parámetros recibe reponer()?
Recibe un parámetro: cantidad, de tipo int.

8. ¿Qué atributos deberían implementarse como privados en Java?
Los tres atributos:

private String nombre;

private double precio;

private int stock;