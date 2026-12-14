
package actividad35;

public class Alumno {
    private String nombre;
    private int edad;
    private static int contador = 0;
    
    public Alumno(String nombre, int edad){
    this.nombre = nombre;
    this.edad = edad;
    contador ++;
    }
    
    public static int getContador(){
        return contador;
}
    
    public String getNombre(){
    return nombre;
    }
    
    public int getEdad(){
    return edad;
    }
}
