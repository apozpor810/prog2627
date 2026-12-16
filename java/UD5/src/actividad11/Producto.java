/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad11;

/**
 *
 * @author Cristineya
 */
public class Producto {
    String nombre;
    double precio;
    int stock;
    String categoria;

    void mostrarInformacion() {
        System.out.println("Producto: " + nombre
                + " | Categoría: " + categoria
                + " | Precio: " + precio + " EUR"
                + " | Stock: " + stock);
    }

    double calcularValorStock() {
        return precio * stock;
    }

    void actualizarStock(int cantidad) {
        if (stock + cantidad >= 0) {
            stock = stock + cantidad;
        } else {
            System.out.println("No hay suficiente stock para restar " + Math.abs(cantidad) + " unidades.");
        }
    }

    boolean tieneStock() {
        return stock > 0;
    }

    void aplicarDescuento(double porcentaje) {
        if (porcentaje >= 0 && porcentaje <= 100) {
            precio = precio - (precio * porcentaje / 100);
        } else {
            System.out.println("Porcentaje de descuento no válido.");
        }
    }
}
