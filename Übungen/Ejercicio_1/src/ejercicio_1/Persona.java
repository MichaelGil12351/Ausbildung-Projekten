
package ejercicio_1;


public class Persona {
    private String nombre;
    private char sexo;
    private int edad;
    
    private final String[] NOMBRES_CHICOS={"Jose","Carlos","Lucas","An","Michael"};
    private final String[] NOMBRES_CHICAS={"Jose","Carlos","Lucas","An","Michael"}; 

    public Persona() {
       nombre=NOMBRES_CHICOS[MetodosSueltos.generaNumeroAleatorio(0, 5)];
    }
    
    
    
}
