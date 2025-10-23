
package Try_catch;

import java.util.Scanner;

public class FinallyPractice
{
  public static void main ( String[] a ) 
  {
    Scanner scan = new Scanner( System.in  );
    int    num=0, div=0 ;

    try
    { 
      System.out.print("Enter the numerator: ");
      num = scan.nextInt();
      System.out.print("Enter the divisor  : ");
      div = scan.nextInt();
      System.out.println( num + " / " + div + " is " + (num/div) + " rem " + (num%div) );
     } 
     catch (ArithmeticException ex )
     { 
      System.out.println("You can't divide " + num + " by " + div);
     } 
     finally
     { 
      System.out.println("If something went wrong, you entered bad data." );
     }
    
    /* If the last catch block catches Exception, then it will catch any type of Exception not caught in the preceeding blocks. Do this so the user sees a pleasant
    error message rather than a confusing stack trace. In the following excerpt, 
     ArithmeticExceptions are caught in the first block, and all other Exceptions in the other.*/
     try
    { 
      System.out.print("Enter the numerator: ");
      num = scan.nextInt();
      System.out.print("Enter the divisor  : ");
      div = scan.nextInt();
      System.out.println( num + " / " + div + " is " + (num/div) + " rem " + (num%div) );
    } 
    catch (ArithmeticException ex )
    { 
      System.out.println("You can't divide " + num + " by " + div);
    } 
    catch (Exception ex )
    { 
      System.out.println("Something went wrong." );
    }
   
    System.out.println("Good-by" );
    
    
    
    
    
   }
}

