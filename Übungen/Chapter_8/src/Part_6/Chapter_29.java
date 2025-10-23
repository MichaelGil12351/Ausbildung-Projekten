
package Part_6;

import java.util.Scanner;


public class Chapter_29 {
    
    
    
    public static void main(String[] args) {
       password();
    }
    
    public static void test1() {
        Scanner sc = new Scanner(System.in);
        
        String name;
        String lastname;
        
        System.out.println("Write your name: ");
        name = sc.next();
        System.out.println("Write your lastname: ");
        lastname = sc.next();
       
        String result = name +" "+ lastname;  
       
        if (name.equals("michael")){
            System.out.println("Hello "+result + " you are the answer for the world");
        }
        else 
            System.out.println("Hello "+result + " u are nobody");
    }
    
    public static void test2 (){
     Scanner sc = new Scanner(System.in);
        System.out.println("Write a word");
        String string = sc.next();
        
        
        System.out.println(string.charAt(0));
        System.out.println(string.charAt(1));
        System.out.println(string.charAt(2));
        System.out.println(string.charAt(3));
        System.out.println(string.charAt(4));
        System.out.println(string.charAt(5));
        System.out.println(string.charAt(6));
       
     
    }
    
    public static void password(){
        
      Scanner sc = new Scanner (System.in);
      String password;
      
        System.out.println("Enter a new password: \n *The must have at least 7 character long, \n *Contain both upper and lower case alphabetic characters \n *Contain at least 1 digit.");  
        password = sc.next();
        
       

            
        {
        if (password != password.toUpperCase()){
            System.out.println("Acceptable password");
        }
         }
    }
}
