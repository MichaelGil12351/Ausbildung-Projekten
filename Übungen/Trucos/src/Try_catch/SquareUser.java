
package Try_catch;
import java.util.* ;

public class SquareUser 
{

  public static void main ( String[] a ) 
  {
//    Scanner scan = new Scanner( System.in  );
//    int num = 0 ;
//    boolean goodData = false;
//
//    while ( !goodData )
//    {
//      System.out.print("Enter an integer: ");
//      
//      try
//      {
//        num = scan.nextInt();      
//        goodData = true;
//      } 
//
//      catch (InputMismatchException  ex )
//      { 
//        System.out.println("You entered bad data." );
//        System.out.println("Please try again.\n" );
//        String flush = scan.next();
//      }
//    }
//
//    System.out.println("The square of " + num + " is " + num*num );
 Divisionpractice();
  }
  
  /*
  A more compact way of showing the hierarchy is:
  Exception

    IOException

    AWTException

    RunTimeException
        ArithmeticException
        NoSuchElementException
            InputMismatchException
        IndexOutOfBoundsException
            ArrayIndexOutOfBoundsException
        Others

  */
  
  
  
  public static void Divisionpractice () {
      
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
     catch (InputMismatchException ex )
     { 
      System.out.println("You entered bad data." );
      System.out.println("Run the program again." );
     }
     catch (ArithmeticException ex )
     { 
      System.out.println("You can't divide " + num + " by " + div);
     } 
  }
}