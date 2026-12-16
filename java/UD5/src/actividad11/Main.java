/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad11;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        Producto prod1 = new Producto();
        prod1.nombre = "Teclado mecánico";
        prod1.precio = 60.0;
        prod1.stock = 12;
        prod1.categoria = "Periféricos";

        prod1.mostrarInformacion();
        System.out.println("Valor total en stock: " + prod1.calcularValorStock() + " EUR");
        System.out.println("¿Tiene stock?: " + prod1.tieneStock());

        // Restamos 5 unidades (venta) y sumamos 3 (reposición)
        prod1.actualizarStock(-5);
        prod1.actualizarStock(3);
        prod1.aplicarDescuento(10);

        System.out.println("--- Estado tras cambios ---");
        prod1.mostrarInformacion();
        System.out.println("Nuevo valor total en stock: " + prod1.calcularValorStock() + " EUR");
    }
}
