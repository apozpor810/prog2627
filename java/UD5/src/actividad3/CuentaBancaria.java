/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad3;

/**
 *
 * @author Cristineya
 */
public class CuentaBancaria {
    String numeroCuenta;
    String titular;
    double saldo;
    String tipoCuenta;

    void ingresar(double cantidad) {
        if (cantidad > 0) {
            saldo = saldo + cantidad;
            System.out.println("Ingreso realizado: +" + cantidad + " EUR");
        } else {
            System.out.println("La cantidad a ingresar debe ser mayor que 0.");
        }
    }

    void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo = saldo - cantidad;
            System.out.println("Retirada realizada: -" + cantidad + " EUR");
        } else {
            System.out.println("No se puede retirar esa cantidad.");
        }
    }

    double consultarSaldo() {
        return saldo;
    }

    void mostrarDatosTitular() {
        System.out.println("Titular: " + titular + " | Cuenta: " + numeroCuenta
                + " | Tipo: " + tipoCuenta + " | Saldo actual: " + saldo + " EUR");
    }
}
