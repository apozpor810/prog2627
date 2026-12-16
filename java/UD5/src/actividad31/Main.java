/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad31;

import java.util.Scanner;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce una temperatura en grados Celsius: ");
        double celsius = teclado.nextDouble();

        double fahrenheit = ConversorTemperaturas.celsiusAFahrenheit(celsius);
        double kelvin = ConversorTemperaturas.celsiusAKelvin(celsius);

        System.out.println("Temperatura introducida: " + celsius + " °C");
        System.out.println("Equivalencia en Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Equivalencia en Kelvin: " + kelvin + " K");
    }
}
