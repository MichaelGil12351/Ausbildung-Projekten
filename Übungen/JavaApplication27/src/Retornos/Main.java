
package Retornos;

import java.util.Scanner;
public class Main {
 
    
    
    public static void main (String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese el numero uno: ");
    int num1= sc.nextInt();
    System.out.print("Ingrese el numero dos: ");
    int num2= sc.nextInt();
    Methodos operacion = new Methodos ();
    
    
        System.out.println("La multiplicacion es: "+ operacion.multiplicar(num1, num2)); 
        System.out.println("La suma es: "+operacion.sumar(num1, num2));
        System.out.println("La resta es: "+ operacion.restar(num1, num2));
        System.out.println("La division es: "+operacion.dividir(num1, num2) );
}
    
    
    
}
