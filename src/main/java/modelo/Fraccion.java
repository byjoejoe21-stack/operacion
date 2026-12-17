
package modelo;

public class Fraccion {
    //Atributos
   public int numerador;
   public int denominador;
   public String tipoFraccion;
    
    //Metodos

    @Override
    public String toString() {
        String res = numerador + "/" +  denominador + "  tipo de Fraccion: " + tipoFraccion;
        return res;
    }
    
}
