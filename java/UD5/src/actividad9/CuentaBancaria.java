/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad9;

/**
 *
 * @author Cristineya
 */
public class CuentaBancaria {
    String titular;
    String numeroCuenta;
    double saldo;

    void mostrarSaldo() {
        System.out.println("Saldo actual (" + numeroCuenta + "): " + saldo + " EUR");
    }

    void ingresar(double cantidad) {
        saldo = saldo + cantidad;
    }

    void retirar(double cantidad) {
        if (tieneSaldo(cantidad)) {
            saldo = saldo - cantidad;
        } else {
            System.out.println("Saldo insuficiente para retirar " + cantidad + " EUR.");
        }
    }

    boolean tieneSaldo(double cantidad) {
        return saldo >= cantidad;
    }
}