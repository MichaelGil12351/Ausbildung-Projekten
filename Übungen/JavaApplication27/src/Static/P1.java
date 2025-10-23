

package Static;


public class P1 {
    
    private static final String f1= "Primera frase";                            // Al hacerlo static ahora le pertenece a la clase !!, Al hacer FINAL significa que nunca lo podremos modificar
    
    private static int sumar (int n1, int n2){                                  //metodo estatico, necesita un return siempre!
        int suma = n1+n2;
        return suma;
    }
    
    
    
    public static void main (String[] args){
        P1 ob1= new P1 ();                                                      // creacion de objetos
        P1 obj2 = new P1();
        
        
      
        
        
        System.out.println(P1.f1);                                            // Aqui llamamos a la clase y el atributo de nombre f1 Frase uno
        System.out.println(P1.sumar(5, 10));                            // pero los statics tambien tienen metodos, como por ejemplo aqui
        System.out.println(obj2.f1);
    }
}






