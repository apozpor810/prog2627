
package actividad46;

public enum ColorSemaforo {
    ROJO(1), 
    AMARILLO(2), 
    VERDE(3);
    
    private int color;
    
    ColorSemaforo(int color){
    this.color = color;
}
    
    public int getColor(){
    return color;
    }
    
}
