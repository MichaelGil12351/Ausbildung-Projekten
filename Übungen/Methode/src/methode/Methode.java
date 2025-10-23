
package methode;


public class Methode {

  
    public static void main(String[] args) {
      System.out.println("vor");    
        System.out.print("El senor " +Nombres()+ " mejor conocido como el mejor");
        System.out.println(" tiene "+Edades()+ " anos de edad");
      System.out.println("nach");
    }
    
   public static String Nombres() {
       String nombre= "Michael";
       String apellido= " Wagner";
       String nombreCompleto = nombre+apellido;
       return nombreCompleto;
   }
   
   public static int Edades (){
       int Edad = 10;
       int EdadMama= 5;
       int Edadzsm= Edad+EdadMama;
               
       return Edadzsm;
   }
    
}
