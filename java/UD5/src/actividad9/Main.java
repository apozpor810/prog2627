/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad9;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.titular = "Javier Morales";
        cuenta.numeroCuenta = "ES98 2100 0813 61 0123456789";
        cuenta.saldo = 500.0;

        cuenta.mostrarSaldo();

        cuenta.ingresar(250.0);
        cuenta.mostrarSaldo();

        System.out.println("¿Tiene saldo para 600 EUR?: " + cuenta.tieneSaldo(600.0));
        cuenta.retirar(600.0);
        cuenta.mostrarSaldo();

        System.out.println("¿Tiene saldo para 300 EUR?: " + cuenta.tieneSaldo(300.0));
        cuenta.retirar(300.0);
        cuenta.mostrarSaldo();
    }
}
