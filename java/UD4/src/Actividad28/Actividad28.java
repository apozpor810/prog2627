/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad28;

import java.util.Scanner;

/**
 *
 * @author Cristineya
 */
public class Actividad28 {
  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Solicitar frase y posiciones
        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();

        System.out.print("Introduce la posición de inicio: ");
        int inicio = sc.nextInt();

        System.out.print("Introduce la posición de fin: ");
        int fin = sc.nextInt();

        int longitud = frase.length(); // Los espacios también cuentan en length()[cite: 72]

        // 2. Comprobaciones previas a substring()
        if (inicio < 0) {
            System.out.println("Error: la posición de inicio no puede ser negativa.");
        } else if (fin > longitud) {
            System.out.println("Error: la posición final (" + fin + ") supera la longitud de la frase (" + longitud + ").");
        } else if (inicio > fin) {
            System.out.println("Error: la posición de inicio no puede ser mayor que la posición final.");
        } else {
            // substring(inicio, fin) incluye 'inicio' y excluye 'fin'
            String subcadena = frase.substring(inicio, fin);
            System.out.println("Subcadena extraída: \"" + subcadena + "\"");
        }

        // 3. Ampliación: extraer la primera palabra con indexOf(" ") y substring()
        // Opcional: si quieres ignorar espacios iniciales, podrías hacer frase = frase.trim();[cite: 88]
        int posicionEspacio = frase.indexOf(" "); // Devuelve -1 si no encuentra espacio[cite: 83]

        if (frase.isEmpty()) {
            System.out.println("La frase está vacía, no hay primera palabra.");
        } else if (posicionEspacio != -1) {
            String primeraPalabra = frase.substring(0, posicionEspacio);
            System.out.println("Primera palabra: \"" + primeraPalabra + "\"");
        } else {
            // Si no hay espacios, toda la frase es una única palabra
            System.out.println("Primera palabra: \"" + frase + "\"");
        }
    }
}  

