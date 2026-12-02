
package actividad20;

public class Producto {
    String nombre;
    double precio;
    int stock;
    
    public Producto(String nombre, double precio, int stock){
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;   
    }
    
   void mostrarInformacion(){
   System.out.println("El nombre del producto es " + nombre);
   System.out.println("El precio del producto es " + precio);
   System.out.println("Hay " + stock + " del producto " + nombre);
   }
}
