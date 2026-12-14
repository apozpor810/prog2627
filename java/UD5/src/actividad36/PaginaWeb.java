
package actividad36;

public class PaginaWeb {
        private String nombre;
    private int edad;
    private static int visitas = 0;
    
    public PaginaWeb(String nombre){
    this.nombre = nombre;
    visitas++;
    }
    
    public static int getVisitar(){
        return visitas;
}
    
    public String getNombre(){
    return nombre;
    }
}
