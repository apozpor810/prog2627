package actividad17;

import java.util.Scanner;

public class Random {
    Scanner sc = new Scanner(System.in);
    String nombre;
    int maximo;

    void pedirDatos() {
        System.out.println("Introduce tu nombre:");
        nombre = sc.nextLine();

        System.out.println("Introduce el numero maximo:");
        maximo = sc.nextInt();
    }

    int generarNumero() {
        return (int) (Math.random() * (maximo + 1));
    }
}