
package vista;

import modelo.Fraccion;


public class Principal {
    
    
    public static void main(String[] args) {
        
        System.out.println("HOLA");
        
        
        Fraccion f1 = new Fraccion();
        f1.numerador = 3;
        f1.denominador =5;
        f1.tipoFraccion = "propia";
        
        //------------------------------
        Fraccion f2 = new Fraccion();
        f2.numerador = 10;
        f2.denominador = 5;
        f2.tipoFraccion = "propia";
        //------------------------------
        Fraccion res = f1.suma(f2);
        //--------------------------
        System.out.println(f1);
        
        System.out.println(f2);
        
        System.out.println(res);
        
    
    }
}
