
package pkgfor;

import java.util.Scanner;


public class For {

    
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    
    String name;
    
    
    System.out.println("Enter name:");
    
    name = sc.nextLine();
    
        if (!name.matches("[a-zA-Z_]+")) {
            
    System.out.println("Invalid name");
    
        }
    String number;
    
    System.out.println("Enter number:");
    
    number = sc.nextLine();
    
        if (!number.matches("[0-9]+")) {
            
    System.out.println("Invalid number");
} 
      
      
      
      
       
}
}