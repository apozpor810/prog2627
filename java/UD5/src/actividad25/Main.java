/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad25;

/**
 *
 * @author Cristineya
 */
public class Main {
    public static void main(String[] args) {
        // 1. Crear dos personas
        Persona persona1 = new Persona("Marta", 24);
        Persona persona2 = new Persona("Diego", 30);

        // 2. Mostrar sus datos
        System.out.println("--- Datos iniciales ---");
        persona1.mostrarInformacion();
        persona2.mostrarInformacion();

        // 3. Modificar la edad de una de ellas
        persona1.setEdad(25);
        System.out.println("\n--- Tras actualizar la edad de Marta a 25 ---");
        persona1.mostrarInformacion();

        // 4. Intentar asignarle una edad negativa
        System.out.println("\n--- Intento de asignar edad negativa (-5) a Marta ---");
        persona1.setEdad(-5);

        // 5. Comprobar que no se ha modificado incorrectamente
        System.out.println("Edad actual de Marta (con getEdad()): " + persona1.getEdad());
        persona1.mostrarInformacion();
    }
}
