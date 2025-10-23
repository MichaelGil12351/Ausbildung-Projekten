
package arrays;

import java.util.Scanner;


public class Arrays {

 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero");
     int days=sc.nextInt();
     String ndays="";
     
     switch (days) {
         case 1 -> ndays= "sunday";
         case 2 -> ndays= "monday";
         case 3 -> ndays= "tuesday";
         case 4 -> ndays= "wednesday";
         case 5 -> ndays= "thursday";
         case 6 -> ndays= "friday";
         case 7 -> ndays= "sunday";
         default -> System.out.println("numero incorrecto");

         
         
     }
        
        System.out.println(ndays);
        
    }   
    }
    
