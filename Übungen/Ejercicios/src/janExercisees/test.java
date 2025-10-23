/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package janExercisees;

/**
 *
 * @author mwa
 */
public class test {
    public static void main (String[] args)
    {
        int [] numbers = {2,4,6,-3,5};
        int total= 0;
        
        int min = numbers [0];
        int max = numbers [0];
        
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i]>max){
                max = numbers[i];
            }
            if (numbers[i]<min){
                min = numbers[i];
            }
            total += numbers[i];
//           min = (numbers[i] < min) ? numbers[i] : min;
//           max = (numbers[i] > max) ? numbers[i] : max;
        }
        
        System.out.println("max = " +max +", min= "+ min);
        System.out.println("total "+ total);
    }
}
