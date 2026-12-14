
package utilidades;

public class CalculadoraNotas {

    static double media;
    
    public static double calcularMedia(double nota1, double nota2, double nota3){
        
        
        media = (nota1 + nota2 + nota3)/3;
    return media;
    }
    
    public static void esAprobado(){
    if (media < 5){
    System.out.println("Este alumno esta suspenso");
    }
    
    else {
    System.out.println("Este alumno esta aprobado");
    }
    }
}
