package actividad46;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Selecciona una de las opciones");
        System.out.println("1 Rojo");
        System.out.println("2 Amarillo");
        System.out.println("3 Verde");
        System.out.println("");
        
        int opcion = sc.nextInt();

        System.out.println("");
        
        switch (opcion) {
            case 1:
                ColorSemaforo color1 = ColorSemaforo.ROJO;
                System.out.println(color1 + ": Detenerse");

                break;
            case 2:
                ColorSemaforo color2 = ColorSemaforo.AMARILLO;
                System.out.println(color2 + ": Precaucion");

                break;
            case 3:
                ColorSemaforo color3 = ColorSemaforo.VERDE;
                System.out.println(color3 + ": Continuar");

                break;

            default:
                System.out.println("No ha seleccionado ninguna opcion de las indicadas");
                break;
        }
    }
}
