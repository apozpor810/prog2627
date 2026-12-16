/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad33;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        // 1. Crear dos objetos Rectangulo con dimensiones diferentes
        Rectangulo rect1 = new Rectangulo(6.0, 4.0);
        Rectangulo rect2 = new Rectangulo(10.5, 3.0);

        // 2. Calcular áreas y perímetros con métodos de instancia
        System.out.println("--- Rectángulo 1 (6.0 x 4.0) ---");
        System.out.println("Área: " + rect1.calcularArea());
        System.out.println("Perímetro: " + rect1.calcularPerimetro());

        System.out.println("\n--- Rectángulo 2 (10.5 x 3.0) ---");
        System.out.println("Área: " + rect2.calcularArea());
        System.out.println("Perímetro: " + rect2.calcularPerimetro());

        // 3 y 4. Calcular el área de otro rectángulo sin crear objeto (método estático)
        double areaDirecta = Rectangulo.calcularArea(8.0, 5.0);
        System.out.println("\n--- Cálculo estático (8.0 x 5.0) ---");
        System.out.println("Área sin instanciar: " + areaDirecta);
    }
}
