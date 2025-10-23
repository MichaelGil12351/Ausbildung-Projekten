/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Try_catch;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author mwa
 */
public class SquareFix 
{

  public static void main ( String[] a )
  {
    Scanner scan = new Scanner( System.in  );
    int num ;

    System.out.print("Enter an integer: ");

    try
    { 
      num    = scan.nextInt();      
      System.out.println("The square of " + num + " is " + num*num );
    } 

    catch ( InputMismatchException ex )
    { 
      System.out.println("You entered bad data." );
      System.out.println("Run the program again." );
    } 

    System.out.println("Good-by" );
  }}

//    
//    try
//{
//  // statements which might throw 
//  // various types of exceptions
//}
//
//catch ( SomeExceptionType ex )
//{
//  // statements to handle this
//  // type of exception
//}
//
//catch ( AnotherExceptionType ex )
//{
//  // statements to handle this
//  // type of exception
//}
//
//catch ( YetAnotherExceptionType ex )
//{
//  // statements to handle this
//  // type of exception
//}
//
//// Statements following the structure
//  }
  
  
  

