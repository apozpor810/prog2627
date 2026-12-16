/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad37;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        // Crear cinco coches
        Coche coche1 = new Coche("Toyota", "Yaris");
        Coche coche2 = new Coche("Hyundai", "i30");
        Coche coche3 = new Coche("Mazda", "3");
        Coche coche4 = new Coche("Ford", "Focus");
        Coche coche5 = new Coche("Volkswagen", "Golf");

        // Mostrar la información de cada uno
        System.out.println("--- Coches registrados ---");
        coche1.mostrarInformacion();
        coche2.mostrarInformacion();
        coche3.mostrarInformacion();
        coche4.mostrarInformacion();
        coche5.mostrarInformacion();

        // Consultar el número total de coches
        System.out.println();
        Coche.mostrarTotalCoches();
    }
}
