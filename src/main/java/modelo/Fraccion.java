
package modelo;

public class Fraccion {
    //Atributos
   public int numerador;
   public int denominador;
   public String tipoFraccion;
   
    
    //Metodos
   public Fraccion suma(Fraccion fra2){ 
   int den_res = denominador*fra2.denominador;
   int num_res = numerador*fra2.denominador + denominador *fra2.numerador;
   Fraccion nuevo = new Fraccion();
   nuevo.numerador = num_res;
   nuevo.denominador = den_res;
   return nuevo;
   
   
   
    public Fraccion resta(Fraccion fra2){ 
   int den_res = denominador*fra2.denominador;
   int num_res = numerador*fra2.denominador - denominador *fra2.numerador;
   Fraccion nuevo = new Fraccion();
   nuevo.numerador = num_res;
   nuevo.denominador = den_res;
   return nuevo;
   
   
   
  
   
    
   
   }

    @Override
    public String toString() {
        String res = numerador + "/" +  denominador + "  tipo de Fraccion: " + tipoFraccion;
        return res;
    }
    
}
