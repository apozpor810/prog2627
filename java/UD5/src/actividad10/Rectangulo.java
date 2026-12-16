/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad10;

/**
 *
 * @author Cristineya
 */
public class Rectangulo {
    double base;
    double altura;

    double calcularArea() {
        return base * altura;
    }

    double calcularPerimetro() {
        return 2 * (base + altura);
    }

    boolean esCuadrado() {
        return base == altura;
    }

    void mostrarInformacion() {
        System.out.println("Base: " + base
                + " | Altura: " + altura
                + " | Área: " + calcularArea()
                + " | Perímetro: " + calcularPerimetro());
    }
}
