package ÜBUNGEN ; 

import java.util.Scanner;

public class ÜBUNGEN {
    public static void main(String[] args)
    {
            String [] names = new String[5]; //Die größe eines Arrays wird immer bei der Initialisierung festgelegt

            names[0]= "Michael";
            names[1]="Carlos";
            names[2]="Jose";
            names[3]="Jose carlos";
            names[4]="Jose Manuel";
            
           
            
            for (int i =0; i <names.length; i++) {
                System.out.println(names[i]);
            }
            
    } 

}     