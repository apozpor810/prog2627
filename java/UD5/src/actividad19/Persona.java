package actividad19;

public class Persona {

    String nombre;
    int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    void mostrar() {

        System.out.println("Tu nombre es " + nombre);
        System.out.println("Tu edad es " + edad);

    }

}
