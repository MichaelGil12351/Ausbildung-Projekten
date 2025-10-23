
package Ifelse;


public class NewClass {
    public static void main(String[] args) {
        
        
        System.out.println(numero(22));
    }
    
    public static String numero (int age){
        return age >= 18 ? "Adult" : "Child";                           //retorna dependiendo si la edad es mayor o igual a 18?? entonces retorname un adulto o un nino
    }
}
