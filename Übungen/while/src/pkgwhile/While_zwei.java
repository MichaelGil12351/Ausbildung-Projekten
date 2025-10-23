
package pkgwhile;

import java.util.Scanner;


public class While_zwei {
    public static void main(String[] args){
   Scanner scanner = new Scanner (System.in);
   System.out.println("Geben sie ein Zahl ein");
   int num1 = scanner.nextInt();
   System.out.println("Das ist die Mutiplikationstabelle von "+num1);
   int num2 = 1;
   
   
   for (int i=0;i<10;i++) {
       System.out.println(num1*num2);
       num2++;
   }
        }
}

