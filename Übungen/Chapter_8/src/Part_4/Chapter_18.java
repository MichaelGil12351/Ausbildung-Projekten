package Part_4;

import java.util.Scanner;

public class Chapter_18 {

    public static void main(String[] args) {
        Exercise_10();
    }
    
    public static void start()
    {
        Exercise_10();
    }

    public static void Exercise_1() {
        Scanner scan = new Scanner(System.in);
        int value;
        int sum = 0;

        System.out.println("Sum (enter 0 to quit): ");
        value = scan.nextInt();

        while (value != 0) {
            sum = value + sum;
            System.out.println("Enter the next integer (enter 0 to quit): ");
            value = scan.nextInt();
        }
        System.out.println("La suma de todo es: " + sum);
    }

    public static void Exercise_2() {
        Scanner scan = new Scanner(System.in);
        int initialMiles;
        int finalMiles;
        int gallon;
        int sum;
        System.out.println("Enter Initial Miles (enter -1 to exit): ");
        initialMiles = scan.nextInt();
        while (initialMiles != -1) {
            System.out.println("Enter the Final miles: ");
            finalMiles = scan.nextInt();
            System.out.println("Enter the gallon: ");
            gallon = scan.nextInt();
            sum = (finalMiles - initialMiles) / gallon;
            System.out.println("Miles per Gallon: " + sum);

            System.out.println("Enter new Initial Miles(enter -1 to exit): ");
            initialMiles = scan.nextInt();
        }

    }

    public static void Exercise_3() {
        Scanner scan = new Scanner(System.in);
        double weight, ajuro = 3;
        System.out.println("Weight of Order: ");
        weight = scan.nextInt();
        while (weight != 0) {

            if (weight > 10) {
                ajuro = 0.50 + (0.25 * weight);
            }
            System.out.println("Shipping Cost: " + ajuro + "$\n");
            System.out.println("Weight of Order: ");
            weight = scan.nextInt();

        }

    }

    public static void Exercise_4() {
        Scanner sc = new Scanner(System.in);
        double x;
        double sum;
        String ret = "y";
        while (ret.equals("y")) {

            System.out.println("Enter at value for X?");
            x = sc.nextInt();
            System.out.println("7x³-3x²+4x-12");
            sum = 7 * x * x * x - 3 * x * x + 4 * x - 12;
            System.out.println("The resultat of the polynomial at x is: " + sum);
            System.out.println("continue y or n ?");
            ret = sc.next();
        }

        System.out.println("bis dann");
    }
    public static void Exercise_5(){
        double num1,num2, sum;
        
        String y = "yes";
        
        
        while (y.equals("yes")){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the first number: ");
            num1 = sc.nextDouble();
            System.out.println("Enter the second number: ");
            num2 = sc.nextDouble();
            System.out.println("continue yes or not? ");
            y = sc.next();
        }
    
        System.out.println("Danke, das wars");

}
    
    public static void Exercise_10(){
    double dollars = 18000.00 ;
    final  double interest = 0.05;
    int    year = 0;     

    while ( dollars < 1000000.00 )
    {
      // add another year's interest

      dollars = dollars + dollars*interest; 

      year    = year + 1;
    }

    System.out.println("It took " + year + " years to reach your goal.");
  }
}