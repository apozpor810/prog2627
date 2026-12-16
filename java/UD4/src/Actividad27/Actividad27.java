
package Actividad27;

import java.util.Scanner;

public class Actividad27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean contiene = false;
        boolean comienza = false;
        boolean termina = false;
        
        System.out.println("Ingresa tu frase");
        String frase = sc.nextLine();
        System.out.println("Inserta la palabra que quiere buscar en la frase");
        String palabra = sc.nextLine();
        System.out.println("");
        
        String minusculas1 = frase.toLowerCase();
        String minusculas2 = palabra.toLowerCase();
        
        if (minusculas1.contains(minusculas2)){
        contiene = true;
        }
        
        if (minusculas1.startsWith(minusculas2)){
        comienza = true;
        }
        
        if (minusculas1.endsWith(minusculas2)){
        termina = true;
        }
        
        System.out.println("¿Contiene la palabra? " + contiene);
        System.out.println("La palabra esta por el carecter numero " + minusculas1.indexOf(minusculas2));
        System.out.println("¿Comienza por ella? " + comienza);
        System.out.println("¿Termina por ella? " + termina);
    }
}
