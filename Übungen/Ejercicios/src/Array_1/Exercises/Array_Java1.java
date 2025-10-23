package Array_1.Exercises;

import java.util.Arrays;
import java.util.Scanner;

public class Array_Java1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How many elements? ");
        int n = sc.nextInt();

        while (n > 20 || n <= 0) {
            System.out.println("Invalid number, try again ");
            n = sc.nextInt();
        }

        int[] numbers = new int[n];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter the number: ");
            numbers[i] = sc.nextInt();
        }

        for (int fnumbers : numbers) {
            System.out.println(fnumbers);
        }

        printArrayOfIntegers(numbers);

    }

    private static void printArrayOfIntegers(int[] numbers) {

        System.out.print("The elements are: ");
        System.out.println(Arrays.toString(numbers));
    }

//    public static void arraySum()
//    {
//        int[] val = {0,1,2,3};        
//        int sum = val[0]+val[1]+val[2]+val[3];     
//        System.out.println("Sum of all numbers = " + sum);
//    }
//
//
//    public static void basic()  
//    {
//        Scanner sc = new Scanner (System.in);
//        System.out.println("Enter the leght of number: ");
//       int cont=sc.nextInt();
//
//        Double array[] = new Double[cont];
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.println((i+1)+" Enter the number ");
//            array[i] = sc.nextDouble(); 
//
//
//        }
//        for (Double fArray : array ){
//            System.out.println("The number is "+fArray);
//        }
//
//    }
}
