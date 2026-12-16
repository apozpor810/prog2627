
package Actividad24;

import java.util.Scanner;

public class Actividad24 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        boolean iguales = false;
        boolean igualesMayus = false;
        boolean longitud = false;
        boolean caracter = false;
 
        System.out.println("Ingresa tu primera palabra");
        String palabra1 = sc.nextLine();
        System.out.println("Ingresa tu segunda palabra");
        String palabra2 = sc.nextLine();       
        
        System.out.println("");
        
        if (palabra1.equals(palabra2)){
        iguales = true;
        }
        
        if (palabra1.equalsIgnoreCase(palabra2)){
        igualesMayus = true;
        }
        
        if (palabra1.length() == palabra2.length()){
        longitud = true;
        }
        
        if (palabra1.charAt(0) == palabra2.charAt(0)) {
        caracter = true;
        }
        
        System.out.println("¿Son iguales?" + iguales);
        System.out.println("¿Son iguales ignorando mayúsculas?" + igualesMayus);
        System.out.println("¿Tienen la misma longitud?" + longitud);
        System.out.println("¿Empiezan por el mismo caracter?" + caracter);
        
     }
}
