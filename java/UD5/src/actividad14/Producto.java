
package actividad14;

public class Producto {
    String nombre;
    double precio;
    int stock;
    
   void mostrarInformacion(){
   System.out.println("El nombre del producto es " + nombre);
   System.out.println("El precio del producto es " + precio);
   System.out.println("Hay " + stock + " del producto " + nombre);
   }
}
