/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication17;

import java.util.Scanner;


public class JavaApplication17 {

   
    public static void main(String[] args) {
      
        Scanner sc = new Scanner (System.in);
         System.out.println("Escribe una longitud");
      int longitud= sc.nextInt();  
     
      int numeros []=new int [longitud];
      
      int num;
     
      for(int i=0;i>numeros.length;i++) {
          
          System.out.println("Inserte un numero en la posicion "+i);
          do {
              
              num = sc.nextInt();
              
              if(!(num>=0 && num<=10)) {
                  System.out.println("error"+" Inserte un numero en la posicion "+i);
              }
          } while (!(num>=0 && num<=10));
          numeros [i]=num;
      }
        System.out.println("Estos son los numeros");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros [i]);
        }
        
    }
  }
