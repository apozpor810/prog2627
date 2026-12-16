
package Actividad23;

import java.util.Scanner;

public class Actividad23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa tu nombre");
        String nombre = sc.nextLine();
        
        System.out.println("Ingresa tu primer apellido");
        String apellido1 = sc.nextLine();
        
        System.out.println("Ingresa tu segundo apellido");
        String apellido2 = sc.nextLine();
        
        String nombreCompleto = nombre + " " + apellido1 + " " + apellido2;
        
        System.out.println("");
        
        System.out.println("Tu nombre completo es: " + nombreCompleto);
        System.out.println("El numero de caracteres es: " + nombreCompleto.length());
    }
}
