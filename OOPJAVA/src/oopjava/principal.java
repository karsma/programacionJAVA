
package oopjava;

import pkg_Modulo_Vehiculos.Vehiculos;

/**
 *
 * @author TRON2
 */
public class principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Vehiculos  v = new Vehiculos("Toyota", 150, "Yaris", "2025"); //instancia del objeto
       
       System.out.println("el Vehiculo que acabas de crear cual es su marca: " + v.getMarca());
       
       System.out.println( v.toString());
       v.frenar(50);
       System.out.println( v.toString());
       v.acelerar(200);
       System.out.println( v.toString());
       v.frenar(174);
       System.out.println( v.toString());
       
        System.out.println("MANDE A PINTAR MI CARRO");
        System.out.println("Que color tiene ahorita: " + v.getColor());
        System.out.println("ya pintamos el Carro");
        v.setColor("VERDE PMT");
        System.out.println("El color de mi carro ahora es:" + v.getColor());
        
        v.setColor(""); // estoy modificando el valor color
        System.out.println("El color de mi carro ahora es:" + v.getColor());
        
    }
    
}
