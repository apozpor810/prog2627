/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad32;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = teclado.nextInt();

        System.out.println("\n--- Resultados para " + num1 + " ---");
        System.out.println("¿Es par?: " + UtilidadesMatematicas.esPar(num1));
        System.out.println("¿Es positivo?: " + UtilidadesMatematicas.esPositivo(num1));

        System.out.println("\n--- Resultados para " + num2 + " ---");
        System.out.println("¿Es par?: " + UtilidadesMatematicas.esPar(num2));
        System.out.println("¿Es positivo?: " + UtilidadesMatematicas.esPositivo(num2));

        System.out.println("\n--- Comparación y múltiplos ---");
        System.out.println("¿" + num1 + " es múltiplo de " + num2 + "?: "
                + UtilidadesMatematicas.esMultiplo(num1, num2));
        System.out.println("Mayor entre " + num1 + " y " + num2 + ": "
                + UtilidadesMatematicas.mayor(num1, num2));
    }
}
