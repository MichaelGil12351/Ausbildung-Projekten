package Array_1.metodos_Array;

import java.util.Arrays;
import java.util.Scanner;

public class metodosArray_2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int array[] = new int[5];
        array[0] = 1;
        array[1] = 5;
        array[2] = 15;
        array[3] = 9;
        array[4] = 5;
        
        Arrays.sort(array);                                     // Este metodo, ordena los numeros de forma decreciente a creciente
        
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
        

    }
}
