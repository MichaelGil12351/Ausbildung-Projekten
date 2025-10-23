
package Part_6;

import java.util.Scanner;


public class Chapter_31 {
     public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);

    double startMiles, endMiles, gallons;

    System.out.print("Enter first reading: " ); 
    startMiles = scan.nextDouble();

    System.out.print("Enter second reading: " ); 
    endMiles = scan.nextDouble();

    System.out.print("Enter gallons: " ); 
    gallons  = scan.nextDouble();

    Car car = new Car( );

    //System.out.println( "Miles per gallon is "  + car.calculateMPG() );
    }
     
     public static void test1() {
         
     }
}
