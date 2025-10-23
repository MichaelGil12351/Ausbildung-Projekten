package Array_1.discoDuro;

import java.util.Scanner;

public class discoDuro_2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String frase = sc.next();
        
        char caracter[] = new char [frase.length()];
        
        
        for (int i = 0; i < frase.length(); i++) {
            caracter [i] = frase.charAt(i);
            System.out.println(caracter[i]);
        }
 
    }

}
