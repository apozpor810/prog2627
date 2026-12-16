/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad8;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        
    
    Libro libro1 = new Libro();
        libro1.titulo = "El nombre del viento";
        libro1.autor = "Patrick Rothfuss";
        libro1.numeroPaginas = 662;
        libro1.precio = 22.50;

        libro1.mostrarInformacion();
        System.out.println("¿Es extenso?: " + libro1.esLibroExtenso());

        libro1.aplicarDescuento(15);
        System.out.println("Tras aplicar un 15% de descuento:");
        libro1.mostrarInformacion();
    }
}
