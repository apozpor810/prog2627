/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad37;

/**
 *
 * @author Cristineya
 */
public class Coche {
    private String marca;
    private String modelo;
    private static int totalCoches = 0;

    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        totalCoches++;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo);
    }

    public static void mostrarTotalCoches() {
        System.out.println("Total de coches creados: " + totalCoches);
    }
}