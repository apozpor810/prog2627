/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad27;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Elena Martín", 300.0);
        cuenta.mostrarInformacion();

        // Ingreso válido
        cuenta.ingresar(150.0);
        cuenta.mostrarInformacion();

        // Ingresos no válidos (0 y negativo)
        cuenta.ingresar(0);
        cuenta.ingresar(-40.0);

        // Retirada válida
        cuenta.retirar(100.0);
        cuenta.mostrarInformacion();

        // Retiradas no válidas (0, negativo y superior al saldo disponible)
        cuenta.retirar(0);
        cuenta.retirar(-20.0);
        cuenta.retirar(1000.0);

        // Comprobación final mediante getters y mostrarInformacion()
        System.out.println("--- Estado final ---");
        System.out.println("Titular: " + cuenta.getTitular() + " | Saldo: " + cuenta.getSaldo() + " EUR");
        cuenta.mostrarInformacion();
    }
}
