
package Part_6;

import java.util.Scanner;


public class Chapter_30 {
    
    
    public static void main (String[] args) {
        test1();
    }
    
    
     public static void test1(){
        
         Scanner sc = new Scanner (System.in);
         String str;
         System.out.print("write: ");        
         str = sc.next();
         int i = 0;
         while (i <str.length() ) {
             System.out.println(str);
             i++;
         }
    }
    
}
