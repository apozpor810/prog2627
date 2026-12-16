/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad21;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        // 1. Primer constructor (título y autor -> 100 páginas por defecto)
        Libro libro1 = new Libro("Cuentos breves", "Elena Gómez");

        // 2. Segundo constructor (título, autor y número de páginas)
        Libro libro2 = new Libro("El Quijote", "Miguel de Cervantes", 863);

        // 3. Mostrar información de ambos
        libro1.mostrarInformacion();
        libro2.mostrarInformacion();
    }
}
