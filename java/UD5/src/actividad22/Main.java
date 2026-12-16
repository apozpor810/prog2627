/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad22;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        // 1. Coche con constructor sin parámetros
        Coche coche1 = new Coche();

        // 2. Dos coches con constructor con parámetros (marca y modelo)
        Coche coche2 = new Coche("Toyota", "Corolla");
        Coche coche3 = new Coche("Seat", "León");

        coche1.mostrarInformacion();
        coche2.mostrarInformacion();
        coche3.mostrarInformacion();
    }
}
