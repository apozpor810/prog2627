
package actividad8;

public class Libro {
    String titulo;
    String autor;
    int numeroPaginas;
    double precio;

    void mostrarInformacion() {
        System.out.println("Título: " + titulo
                + " | Autor: " + autor
                + " | Páginas: " + numeroPaginas
                + " | Precio: " + precio + " EUR");
    }

    boolean esLibroExtenso() {
        return numeroPaginas > 300;
    }

    void aplicarDescuento(double porcentaje) {
        if (porcentaje >= 0 && porcentaje <= 100) {
            precio = precio - (precio * porcentaje / 100);
        } else {
            System.out.println("Porcentaje de descuento no válido.");
        }
    }
}

