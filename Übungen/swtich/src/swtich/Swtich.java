
package swtich;

import java.util.Scanner;


public class Swtich {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
       int [][] n = new int [4][4];
       
         n [0][0] = 9;
         n [0][1] = 1;
         n [0][2] = 2;
         n [1][0] = 3;
         n [1][2] = 4;
         n [1][3] = 5;
         n [2][0] = 6;
         n [2][1] = 7;
        
         
       
        System.out.print("["+n[0][0]+"]");
        System.out.print("["+n[0][1]+"]");
        System.out.println("["+n[0][2]+"]");
        System.out.print("["+n[1][0]+"]");
        System.out.print("["+n[1][3]+"]");
        System.out.println("["+n[1][2]+"]");
        System.out.print("["+n[1][3]+"]");
        System.out.print("["+n[2][0]+"]");
        System.out.println("["+n[2][1]+"]");
       
       
    }   
}
