/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad22;

/**
 *
 * @author Cristineya
 */
public class Coche {
    String marca;
    String modelo;
    int velocidad;

    public Coche() {
        this.marca = "Desconocida";
        this.modelo = "Sin modelo";
        this.velocidad = 0;
    }

    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca
                + " | Modelo: " + modelo
                + " | Velocidad: " + velocidad + " km/h");
    }
}
