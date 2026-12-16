package Actividad22;

import java.util.Scanner;

public class Actividad22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa tu palabra");
        String palabra = sc.nextLine();
        System.out.println("");
        
        int ultima = palabra.length() - 1;
        
        System.out.println("Tu palabra mide: " + palabra.length());
        System.out.println("La primera letra es: " + palabra.charAt(0));
        System.out.println("La ultima letra es: " + palabra.charAt(ultima));
    }
}
