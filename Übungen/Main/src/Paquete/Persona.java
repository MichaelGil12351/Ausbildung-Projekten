
package Paquete;


public class Persona {
   //Atributte
    
    String name="Michael";
    int age = 23;
    String jugoFavorito="Naranja";
    
    
    public Persona (String name, int age, String jugoFavorito){
        this.name=name;
        this.age=age;
        this.jugoFavorito=jugoFavorito;
        
    }
    public void mostrar (){
        System.out.println(name+age+jugoFavorito);
    }
    
}
