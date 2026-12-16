/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad32;

import java.util.Scanner;

/**
 *
 * @author Cristineya
 */
public class Actividad32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();

        // Normalizamos a minúsculas para no distinguir entre mayúsculas y minúsculas
        String minusculas = frase.toLowerCase();

        // Contadores inicializados a 0[cite: 109]
        int totalVocales = 0;
        int contadorA = 0;
        int contadorE = 0;
        int contadorI = 0;
        int contadorO = 0;
        int contadorU = 0;

        // Recorremos desde 0 hasta length() - 1 (condición i < length())[cite: 97]
        for (int i = 0; i < minusculas.length(); i++) {
            char c = minusculas.charAt(i); // Comparamos caracteres con comillas simples[cite: 98]

            if (c == 'a') {
                contadorA++;
                totalVocales++;
            } else if (c == 'e') {
                contadorE++;
                totalVocales++;
            } else if (c == 'i') {
                contadorI++;
                totalVocales++;
            } else if (c == 'o') {
                contadorO++;
                totalVocales++;
            } else if (c == 'u') {
                contadorU++;
                totalVocales++;
            }
        }

        System.out.println("\nNúmero de vocales: " + totalVocales);
        System.out.println("Desglose por vocal:");
        System.out.println("a: " + contadorA);
        System.out.println("e: " + contadorE);
        System.out.println("i: " + contadorI);
        System.out.println("o: " + contadorO);
        System.out.println("u: " + contadorU);
    }
}
