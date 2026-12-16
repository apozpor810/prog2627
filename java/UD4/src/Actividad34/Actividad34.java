/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad34;

import java.util.Scanner;

/**
 *
 * @author Cristineya
 */
public class Actividad34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String texto = sc.nextLine();

        System.out.print("Introduce el carácter a buscar: ");
        // Leemos una línea/palabra y tomamos su primer carácter con charAt(0)
        String entradaChar = sc.nextLine();

        if (entradaChar.isEmpty()) {
            System.out.println("No has introducido ningún carácter.");
            sc.close();
            return;
        }

        char buscado = entradaChar.charAt(0);

        boolean aparece = false;
        int contador = 0;
        int primeraPosicion = -1; // -1 indica que aún no se ha encontrado[cite: 41, 42]
        int ultimaPosicion = -1;
        String posiciones = "";

        // Recorremos la cadena completa para contar y registrar todas las apariciones[cite: 42, 43, 97, 102]
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == buscado) {
                aparece = true;
                contador++;

                if (primeraPosicion == -1) {
                    primeraPosicion = i; // Guardamos solo la primera vez[cite: 42]
                }

                ultimaPosicion = i; // Actualizamos en cada coincidencia[cite: 42, 47]

                if (posiciones.isEmpty()) {
                    posiciones += i;
                } else {
                    posiciones += ", " + i;
                }
            }
        }

        System.out.println("\nAparece: " + aparece);
        System.out.println("Número de apariciones: " + contador);
        System.out.println("Primera posición: " + primeraPosicion);
        System.out.println("Última posición: " + ultimaPosicion);

        if (aparece) {
            System.out.println("Todas las posiciones: " + posiciones);
        } else {
            System.out.println("Todas las posiciones: ninguna");
        }
    }
}
