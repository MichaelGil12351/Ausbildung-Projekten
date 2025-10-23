
package javaapplication18;

import java.util.Scanner;


public class JavaApplication18 {

    
    public static void main(String[] args) {
    
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Inserte una longitud");
        int longitud=sc.nextInt();
        
        int numeros [] = new int [longitud];
        
        int num;
        for (int i = 0; i < numeros.length; i++) {
            
            System.out.println("Inserte un numero en la posicion "+i); 
            
            do {
                
                num=sc.nextInt();
                
                if (!(num>=0 && num<=10)) {
                    System.out.println("Error. Solo numeros del 0-10. Inserte un numero en la posicion "+i);
                }
                
            } while (!(num>=0 && num<=10));
            
            numeros[i]=num;
            
            
        }
        
        
    }
    
}
