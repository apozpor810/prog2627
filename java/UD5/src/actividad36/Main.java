
package actividad36;

public class Main {

    public static void main(String[] args) {
        PaginaWeb pagina1 = new PaginaWeb("Explorer");

        System.out.println("Nombre: " + pagina1.getNombre());
        System.out.println("El numero de visitas actual es " + PaginaWeb.getVisitar());
        System.out.println("");

        PaginaWeb pagina2 = new PaginaWeb("FireFox");

        System.out.println("Nombre: " + pagina2.getNombre());
        System.out.println("El numero de visitas actual es " + PaginaWeb.getVisitar());
        System.out.println("");

        PaginaWeb pagina3 = new PaginaWeb("Chrome");

        System.out.println("Nombre: " + pagina3.getNombre());
        System.out.println("El numero de visitas actual es " + PaginaWeb.getVisitar());
        System.out.println("");

    }
}
