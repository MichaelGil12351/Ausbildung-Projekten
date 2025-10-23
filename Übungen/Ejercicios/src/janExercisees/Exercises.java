package janExercisees;

import java.util.Scanner;

public class Exercises {

    public static void main(String[] args) {
        //System.out.println(ziffernSumme((int) Math.pow(2, 1000)));
//     
//      final long timeStart = System.nanoTime();  
      fibonacciZahlen();
      
      
     
       
//      final long timeEnd = System.nanoTime();
//      long elapsedTime = timeEnd - timeStart;
//        double seconds = (double)elapsedTime / 1_000_000_000.0;
//        System.out.println( seconds);
      
      
      
        
    
    }

    public static void vielFache5() {
        int sum = 1;

        for (int i = 0; i < 1001; i++) {

            if (i % 3 == 0) {
                sum += i;
            } else if (i % 5 == 0) {
                sum += i;
            }

        }
        System.out.println(sum);
    }

    public static void fibonacciZahlen() {
        int num1 = 0;
        int num2 = 1;
        int sum = 0;

        for (int i = 0; i < 20; i++) {
            sum = num1 + num2;
            System.out.println(" " + sum);
            num1 = num2;
            num2 = sum;

        }

        System.out.println("  ");

    }

    public static void kleinstesVielfaches() {

        for (int i = 1; i < 399999999; i++) {          //Die prüft die zahlen bis 4000

            boolean check = false;
            for (int j = 1; j <= 20; j++) {      //Überpruft den rest ob gleich 0 ist.
                if (i % j != 0) {

                    check = true;
                    break;

                }

            }

            //war i durch 1-20 Teilbar ohne Rest?
            if (check == false) {
                System.out.println(i);
            }
        }
    }

    public static int ziffernSumme(int n) {

        {
            if (n == 0) {
                return 0;
            }

            return n % 10 + ziffernSumme(n / 10);
        }

    }

    static void lehrerHilfe() {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many students?");
        int x = sc.nextInt();
        int total = 0;
        int age[] = new int[x];
        int min = 18;
        int max = age[0];

        for (int i = 0; i < age.length; i++) {
            System.out.println("How old is the student n " + (i + 1));
            age[i] = sc.nextInt();
//            min = (age[i] < min) ? age[i] : min;
//            
            if (age[i] < min) {
                min = age[i];
            }
            if (age[i] > max) {
                max = age[i];
            }
//            max = (age[i] > max) ? age[i] : max;
            total += age[i] / x;

        }
        System.out.println("max " + max + " min " + min);
        System.out.println("the average age is : " + total);

    }

    
    
     static void  n(){
         Scanner sc = new Scanner(System.in);
         int num = sc.nextInt();
         int cont=0;
         while(num!=20){
             if(num>20){
                 num=num-4;
             } 
             else{
             num=num*2;    
             } 
             cont++;
         }
         
         System.out.println(cont);
     }
}
