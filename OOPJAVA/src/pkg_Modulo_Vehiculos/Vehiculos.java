
package pkg_Modulo_Vehiculos;


 public class Vehiculos {
    private String marca;       // Toyota
    private String modelo; // el modelo ej: Yaris, Avalon, Corolla
    private String anio;   // el año que representa 
    private double kilometraje; 
    private double velocidad;
    private String color;
    

//propiedades: get y set
    
    public double getVelocidad() {return velocidad ;}
    public String getMarca() {return marca;}
    public String getModelo()  { return modelo; }
    public String getAnio() { return anio; }
    public String getColor() { return color; }
    public void  setColor (String color)  //asignar un color
    { 
        if (color.isEmpty()){
            this.color = "Color no asignado"; 
        }else {
                this.color = color; 
                }
    }
    
    //constructores
    public  Vehiculos (){
        this.marca = "Sin marca - el Vehiculos aun es hierro fundido";
        this.modelo = "Sin modelo";
        this.anio = "anio no asignado";
        this.kilometraje = 0;
        this.velocidad = 0;
        this.color = "Color Aluminio";
    }
    
    //constructo 2
    public  Vehiculos (String marca, double k, String mo, String a ){
        this.marca = marca;
        this.modelo = mo;
        this.anio = a;
        this.velocidad = k;
        this.color = "Color Aluminio";
    }
    
//Metodos (comportamiento a mi Objeto
    
   public void acelerar(double incremento){
        if (incremento < 0) return;
        this.velocidad += incremento;
       
   }
   
    public void frenar(double decremento) {
        if (decremento < 0) return;
        this.velocidad = Math.max(0, this.velocidad - decremento);
    }
   
    
    
    @Override
    public String toString(){
        return "Marca: " + this.marca + ", Modelo: " + this.modelo + ", anio: " + this.anio + ", Velocidad a la que viajo:  " + this.velocidad + " km/h";
    }
  
    
    
}
