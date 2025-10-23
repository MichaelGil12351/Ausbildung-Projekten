
package Array_1.Exercises;


public class Exercise_2 {
    public static void main (String[] args) {
        int [] numbers = {1,2,-3,5,7};
        
        int sum=0;
        int product=1;
        double average;
        
        
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers [i];
            product *= numbers [i];
           
        }
        
        System.out.println(sum);
        System.out.println(product);
    }
}
