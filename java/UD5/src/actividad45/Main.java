
package actividad45;

public class Main {
    public static void main(String[] args) {
        DiaSemana hoy = DiaSemana.SABADO;
        
        System.out.println("Hoy es " + hoy);
        switch (hoy){
            case LUNES -> System.out.println("Es un dia laborable");
            case MARTES -> System.out.println("Es un dia laborable");
            case MIERCOLES -> System.out.println("Es un dia laborable");
            case JUEVES -> System.out.println("Es un dia laborable");
            case VIERNES -> System.out.println("Es un dia laborable");
            case SABADO -> System.out.println("No es un dia laborable");
            case DOMINGO -> System.out.println("No es un dia laborable");
                }
    }
}
