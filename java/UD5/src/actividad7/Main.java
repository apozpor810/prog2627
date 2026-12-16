/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad7;

/**
 *
 * @author Cristineya
 */
public class Main {
   public static void main(String[] args) {
        Temperatura temp1 = new Temperatura();
        temp1.celsius = -3.5;
        temp1.unidad = "°C";

        temp1.mostrarTemperatura();
        System.out.println("¿Es negativa?: " + temp1.esTemperaturaNegativa());
        System.out.println("Equivalente en Fahrenheit: " + temp1.convertirAFahrenheit() + " °F");
    } 
}
