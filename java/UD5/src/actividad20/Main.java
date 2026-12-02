
package actividad20;

public class Main {

    public static void main(String[] args) {
        Producto producto1 = new Producto("Patatas", 3.75, 5);
        Producto producto2 = new Producto("Queso", 4.30, 4);
        Producto producto3 = new Producto("Manzana", 1.30, 6);

        producto1.mostrarInformacion();
        producto2.mostrarInformacion();
        producto3.mostrarInformacion();
    }
}