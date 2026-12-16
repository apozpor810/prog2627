/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad33;

import java.util.Scanner;

/**
 *
 * @author Cristineya
 */
public class Actividad13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un texto: ");
        String texto = sc.nextLine();

        // Contadores inicializados a 0[cite: 109]
        int letras = 0;
        int mayusculas = 0;
        int minusculas = 0;
        int digitos = 0;
        int espacios = 0;
        int otros = 0;

        // Recorremos desde 0 hasta length() - 1[cite: 97, 109]
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (Character.isLetter(c)) {
                letras++;
                if (Character.isUpperCase(c)) {
                    mayusculas++;
                } else if (Character.isLowerCase(c)) {
                    minusculas++;
                }
            } else if (Character.isDigit(c)) {
                digitos++;
            } else if (Character.isWhitespace(c) || c == ' ') {
                espacios++;
            } else {
                otros++;
            }
        }

        System.out.println("\nLetras: " + letras);
        System.out.println("Dígitos: " + digitos);
        System.out.println("Espacios: " + espacios);
        System.out.println("Otros caracteres: " + otros);

        System.out.println("\nDesglose de letras:");
        System.out.println("Mayúsculas: " + mayusculas);
        System.out.println("Minúsculas: " + minusculas);
    }
}
