
package Escuelita;

public class principal {
    public static void main(String[] args) {
        
     Aula aula= new Aula();
        
     if(aula.darClases()){
         aula.crearEstudiante();
         aula.notas();
     }
    }
}
