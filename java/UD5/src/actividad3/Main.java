/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad3;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria();
        cuenta1.numeroCuenta = "ES12 0049 1234 56 1234567890";
        cuenta1.titular = "Ana García";
        cuenta1.saldo = 1200.0;
        cuenta1.tipoCuenta = "Ahorro";

        // Estado inicial
        cuenta1.mostrarDatosTitular();

        // Acciones que modifican el estado
        cuenta1.ingresar(250.0);
        cuenta1.retirar(550.0);

        // Consulta y nuevo estado
        System.out.println("Saldo consultado: " + cuenta1.consultarSaldo() + " EUR");
        cuenta1.mostrarDatosTitular();
    }
}
