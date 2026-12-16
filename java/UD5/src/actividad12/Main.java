/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad12;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        ReservaHotel reserva1 = new ReservaHotel();
        reserva1.nombreCliente = "Lucía Navarro";
        reserva1.numeroNoches = 4;
        reserva1.precioPorNoche = 85.0;
        reserva1.descuentoAplicado = 0.0;
        reserva1.mostrarFactura();

        System.out.println();

        ReservaHotel reserva2 = new ReservaHotel();
        reserva2.nombreCliente = "Carlos Ruiz";
        reserva2.numeroNoches = 9;
        reserva2.precioPorNoche = 85.0;
        reserva2.descuentoAplicado = 0.0;
        reserva2.mostrarFactura();
    }
}
