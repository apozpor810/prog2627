/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad12;

/**
 *
 * @author Cristineya
 */
public class ReservaHotel {
    String nombreCliente;
    int numeroNoches;
    double precioPorNoche;
    double descuentoAplicado; // Porcentaje de descuento (ej. 10.0 para un 10 %)

    void actualizarDescuentoPorEstancia() {
        if (esEstanciaLarga()) {
            descuentoAplicado = 10.0;
        } else {
            descuentoAplicado = 0.0;
        }
    }

    double calcularPrecioSinDescuento() {
        return numeroNoches * precioPorNoche;
    }

    double calcularPrecioFinal() {
        actualizarDescuentoPorEstancia();
        double subtotal = calcularPrecioSinDescuento();
        return subtotal - (subtotal * descuentoAplicado / 100.0);
    }

    boolean esEstanciaLarga() {
        return numeroNoches > 7;
    }

    void mostrarFactura() {
        double sinDescuento = calcularPrecioSinDescuento();
        double finalPrecio = calcularPrecioFinal();

        System.out.println("=== FACTURA DE RESERVA ===");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Noches: " + numeroNoches);
        System.out.println("Precio por noche: " + precioPorNoche + " EUR");
        System.out.println("Estancia larga (> 7 noches): " + esEstanciaLarga());
        System.out.println("Descuento aplicado: " + descuentoAplicado + " %");
        System.out.println("Precio sin descuento: " + sinDescuento + " EUR");
        System.out.println("Precio final: " + finalPrecio + " EUR");
    }
}
