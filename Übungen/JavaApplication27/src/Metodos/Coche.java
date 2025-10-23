
package Metodos;

import java.util.Scanner;

public class Coche {
     Scanner sc = new Scanner(System.in);
                 //Variables globales, Por que en toda la clase se puede usar
   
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
      
  }
  
  public void suma (int num1, int num2){
      suma = num1+num2;
  }
  
  public void resta (int num1, int num2){
      resta = num1-num2;
  }
  public void multiplicar (int num1, int num2) {
      multiplicar = num1*num2;
  }
  public void dividir (int num1, int num2) {
      dividir = num1/num2;
  }
}
