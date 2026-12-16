/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad27;

/**
 *
 * @author Cristineya
 */
public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0.0;
            System.out.println("Saldo inicial negativo no permitido. Se inicializa en 0.0 EUR.");
        }
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            saldo = saldo + cantidad;
            System.out.println("Ingreso de " + cantidad + " EUR realizado correctamente.");
        } else {
            System.out.println("Error: no se permiten ingresos iguales o inferiores a cero (" + cantidad + " EUR).");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: no se permiten retiradas iguales o inferiores a cero (" + cantidad + " EUR).");
        } else if (cantidad > saldo) {
            System.out.println("Error: saldo insuficiente para retirar " + cantidad + " EUR (disponible: " + saldo + " EUR).");
        } else {
            saldo = saldo - cantidad;
            System.out.println("Retirada de " + cantidad + " EUR realizada correctamente.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Titular: " + titular + " | Saldo actual: " + saldo + " EUR");
    }
}
