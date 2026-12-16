/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad26;

/**
 *
 * @author Cristineya
 */
public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        if (precio >= 0) {
            this.precio = precio;
        } else {
            this.precio = 0.0;
            System.out.println("Precio inicial no válido para " + nombre + ". Se asigna 0.0 por defecto.");
        }
        if (stock >= 0) {
            this.stock = stock;
        } else {
            this.stock = 0;
            System.out.println("Stock inicial no válido para " + nombre + ". Se asigna 0 por defecto.");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: el precio no puede ser negativo (" + precio + "). No se modifica.");
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: el stock no puede ser negativo (" + stock + "). No se modifica.");
        }
    }

    public double calcularValorStock() {
        return precio * stock;
    }
}
