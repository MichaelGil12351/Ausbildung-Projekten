/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Try_catch;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 *
 * @author mwa
 */
public class ExceptionThrower {
    
     public void divide(BigDecimal a , BigDecimal b) throws ArithmeticException, IllegalArgumentException
     {
//         if(a == null)
//             throw new IllegalArgumentException(" a darf nicht null sein");
         if(a != null)
            a.add(b);
     }
    
    public void divide() {
        Scanner sc= new Scanner (System.in);
        System.out.println("Bitte geben Sie eine Zahl ein: ");
        int number = sc.nextInt();
        if (number == 0) {
            throw new ArithmeticException("Nicht durch 0 teilen");
            
        }
        if (number == 1) {
            throw new ArithmeticException("Nicht durch 1 teilen");
            
        }
        
        System.out.println(number/2);
    }
}
