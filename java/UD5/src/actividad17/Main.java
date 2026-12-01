package actividad17;

public class Main {
    public static void main(String[] args) {
        Random generador1 = new Random();

        generador1.pedirDatos();
        int numero = generador1.generarNumero();

        System.out.println("Nombre: " + generador1.nombre);
        System.out.println("Numero Random: " + numero);
    }
}