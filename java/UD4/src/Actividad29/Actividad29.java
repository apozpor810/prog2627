/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad29;

import java.util.Scanner;

/**
 *
 * @author Cristineya
 */
public class Actividad29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un nombre completo: ");
        // Usamos nextLine() para leer el texto completo incluyendo espacios[cite: 77]
        String nombreEntrada = sc.nextLine();

        // 1. Eliminar espacios iniciales y finales (los espacios interiores se mantienen)
        String nombreLimpio = nombreEntrada.trim();

        // 2. Texto en mayúsculas[cite: 89]
        String mayusculas = nombreLimpio.toUpperCase();

        // 3. Texto en minúsculas[cite: 89]
        String minusculas = nombreLimpio.toLowerCase();

        // 4. Sustituir los espacios por guiones[cite: 87]
        String conGuiones = nombreLimpio.replace(' ', '-');

        System.out.println("\nResultado:");
        System.out.println(mayusculas);
        System.out.println(minusculas);
        System.out.println(conGuiones);

        sc.close();
    }
}

