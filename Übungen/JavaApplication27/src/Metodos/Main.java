
package Metodos;

import java.util.Scanner;


public class Main {
    
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        Coche carrito = new Coche();
        System.out.println("escribe el primer numero p");        
        int num1= sc.nextInt();
        System.out.println("escribe el otro numero pe");
        int num2 = sc.nextInt();
        carrito.dividir(num1,num2);
        carrito.multiplicar(num1,num2);
        carrito.suma(num1,num2);
        carrito.resta(num1,num2);
        carrito.mostrar();
        
        
    }
}
