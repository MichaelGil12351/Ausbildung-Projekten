package Array_1.metodos_Array;

import java.util.Arrays;

public class metodosArray {

    public static void main(String[] args) {
        int num[] = new int[6];
        Arrays.fill(num, 86);                                // Transforma todos los arrays en el mismo numero  ........ Arrays.fill(nombre array, valor de los numeros)
        int num2[] = Arrays.copyOf(num, 8);        //   Copia los numeros de un Array y los cambia.......... Arrays.copyOf(original, nuevo tamano)

        int num3[] = new int[10];
        int num4[] = new int[9];

        if (Arrays.equals(num3, num4)) {                      // compara si dos Arrays son iguales o diferentes.... Arrays.equals(valor1 , valor2)
                System.out.println("son iguales");
        } else {           
                {
                    System.out.println("son diferentes");
                }
     
//        for (int i = 0; i < num.length; i++) {
//            System.out.println(num[i]);
//        }
         
        }
        System.out.println("--------------");
        for (int i = 0; i < num2.length; i++) {
            System.out.println(num2[i]);
        }
    }
    
    
    
    
    
}
