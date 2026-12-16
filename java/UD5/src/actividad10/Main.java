/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad10;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        Rectangulo rect1 = new Rectangulo();
        rect1.base = 5.0;
        rect1.altura = 3.0;

        rect1.mostrarInformacion();
        System.out.println("¿Es cuadrado?: " + rect1.esCuadrado());

        Rectangulo rect2 = new Rectangulo();
        rect2.base = 4.0;
        rect2.altura = 4.0;

        rect2.mostrarInformacion();
        System.out.println("¿Es cuadrado?: " + rect2.esCuadrado());
    }
}