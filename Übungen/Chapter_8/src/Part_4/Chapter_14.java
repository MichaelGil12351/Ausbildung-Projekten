package Part_4;

import java.util.Scanner;

public class Chapter_14 {

    public static void main(String[] Args) {
        Exercise_2();
    }

    public static void test() {
        Scanner sc = new Scanner(System.in);
        int flour;
        int sugar;

        System.out.println("How much flour do you have?");
        flour = sc.nextInt();
        System.out.println("How much sugar do you have?");
        sugar = sc.nextInt();

        if (flour < 4 && sugar < 4) {
            System.out.println("u cant back a cookie");
        } else {
            System.out.println("u can make");
        }
    }

    public static void Exercise_1() {
        Scanner sc = new Scanner(System.in);
        int caccount, saccount;

        System.out.println("ss");
        caccount = sc.nextInt();
        System.out.println("ss");
        saccount = sc.nextInt();

        if (caccount >= 1000 || saccount >= 1500) {
            System.out.println("u dont need to pay, i love u so much!");
        } else {
            System.out.println("u need to pay 0.15 charge per check");
        }
    }

    public static void Exercise_2() {
          Scanner sc = new Scanner(System.in);
           int rfront,lfront, rrear, lrear;
           
           System.out.println("front right");
           rfront = sc.nextInt();
           System.out.println("front left");
           lfront = sc.nextInt();
           System.out.println("rear right");
           rrear = sc.nextInt();
           System.out.println("rear left");
           lrear = sc.nextInt();

           if(rfront==lfront && rrear==lrear)
               System.out.println("Inflation is ok");
           else 
               System.out.println("Inflation is not ok!");

    }
}
