package calculadora ; 

import java.util.Scanner;

public class Taschenrechner {

  
    public static void main(String[] args) {
           Scanner Calculadora = new Scanner(System.in);
           
           double ersteZahl;
           double zweiteZahl;
           char operator;
           
           System.out.println("Geben Sie Ihre erste Zahl ein: ");
           ersteZahl = Calculadora.nextDouble();
           
           System.out.println("Geben Sie Ihre zweite Zahl ein: ");
           zweiteZahl = Calculadora.nextDouble();
           
           System.out.println("Geben Sie bitte einene Rechenoperator ein (*, /, +, -)");
           operator = Calculadora.next().charAt(0); 
            switch (operator) {
            case '*'->
                System.out.println(ersteZahl * zweiteZahl);
                
            case '/' ->   System.out.println(ersteZahl / zweiteZahl);
              
            case '+'->    System.out.println(ersteZahl + zweiteZahl);
                
            case '-'->    System.out.println(ersteZahl - zweiteZahl);
               
            default ->    System.out.println("Versuch es nochmal");
              
        }
    }
    
    
}
