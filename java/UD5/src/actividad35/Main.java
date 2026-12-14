
package actividad35;

public class Main {
    public static void main(String[] args) {
        Alumno alumno1 = new Alumno("Alex", 24);
        
        System.out.println("Nombre: " + alumno1.getNombre());
        System.out.println("Edad: " + alumno1.getEdad());
        System.out.println("EL numero de alumnos actual es " + Alumno.getContador());
        System.out.println("");
        
        Alumno alumno2 = new Alumno("Maria", 21);
        
        System.out.println("Nombre: " + alumno2.getNombre());
        System.out.println("Edad: " + alumno2.getEdad());
        System.out.println("EL numero de alumnos actual es " + Alumno.getContador());
        System.out.println("");
        
        Alumno alumno3 = new Alumno("Lucia", 22);
        
        System.out.println("Nombre: " + alumno3.getNombre());
        System.out.println("Edad: " + alumno3.getEdad());
        System.out.println("EL numero de alumnos actual es " + Alumno.getContador());
        System.out.println("");
        
        Alumno alumno4 = new Alumno("Antonio", 19);
        
        System.out.println("Nombre: " + alumno4.getNombre());
        System.out.println("Edad: " + alumno4.getEdad());
        System.out.println("EL numero de alumnos actual es " + Alumno.getContador());
        System.out.println("");
    }
}
