/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad26;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        // Crear tres productos
        Producto prod1 = new Producto("Ratón inalámbrico", 25.0, 10);
        Producto prod2 = new Producto("Monitor 24 pulgadas", 150.0, 4);
        Producto prod3 = new Producto("Alfombrilla XL", 12.0, 15);

        // Modificar el precio y el stock de uno de ellos (prod1)
        prod1.setPrecio(29.99);
        prod1.setStock(8);

        // Intentar establecer un precio negativo en prod1
        prod1.setPrecio(-15.0);

        // Mostrar el valor del inventario de cada producto
        System.out.println("--- Valor del inventario ---");
        System.out.println(prod1.getNombre() + " (Precio: " + prod1.getPrecio() + " EUR, Stock: "
                + prod1.getStock() + ") -> Valor: " + prod1.calcularValorStock() + " EUR");
        System.out.println(prod2.getNombre() + " (Precio: " + prod2.getPrecio() + " EUR, Stock: "
                + prod2.getStock() + ") -> Valor: " + prod2.calcularValorStock() + " EUR");
        System.out.println(prod3.getNombre() + " (Precio: " + prod3.getPrecio() + " EUR, Stock: "
                + prod3.getStock() + ") -> Valor: " + prod3.calcularValorStock() + " EUR");
    }
}
