
package Coche;
 
import java.util.Scanner;

public class Coche {
    Scanner sc = new Scanner(System.in);
    double num1;
   
    double num2;             //Variables globales, Por que en toda la clase se puede usar
   
    double suma;
    double resta;
    double multiplicar;
    double dividir ;
    
    
    
    
  public void mostrar(){
        System.out.println("La suma es: "+suma);
        System.out.println("La resta es: "+resta);
        System.out.println("La multiplicacion es: "+ multiplicar);
        System.out.println("La division es: "+dividir);
}  
  
  public void leer (){
      System.out.print("escribe el primer numero: ");
      num1 = sc.nextInt();              //Variables locales, pq estan adentro de un metodo!
      
      System.out.print("escribe el segundo numero: ");
      num2 = sc.nextInt();
  }
  
  public void suma (){
      suma =num1+num2;
  }
  
  public void resta (){
      resta = num1-num2;
  }
  public void multiplicar () {
      multiplicar = num1*num2;
  }
  public void dividir () {
      dividir = num1/num2;
  }
}

