
package principal;

import modelo.Alumno;
import utilidades.CalculadoraNotas;

public class Principal {
    public static void main(String[] args) {
        
        
        Alumno alumno1 = new Alumno();
        Alumno alumno2 = new Alumno();
        Alumno alumno3 = new Alumno();
        Alumno alumno4 = new Alumno();
        
        alumno1.mostrarInformacion();
        alumno2.mostrarInformacion();
        alumno3.mostrarInformacion();
        alumno4.mostrarInformacion();
    }
}
