package actividad14;

public class Main {

    public static void main(String[] args) {
        Producto producto1 = new Producto();
        Producto producto2 = new Producto();
        Producto producto3 = new Producto();

        producto1.nombre = "Patatas";
        producto2.nombre = "Queso";
        producto3.nombre = "Manzana";

        producto1.precio = 3.75;
        producto2.precio = 4.30;
        producto3.precio = 1.30;

        producto1.stock = 5;
        producto2.stock = 4;
        producto3.stock = 6;

        producto1.mostrarInformacion();
        producto2.mostrarInformacion();
        producto3.mostrarInformacion();
    }
}
