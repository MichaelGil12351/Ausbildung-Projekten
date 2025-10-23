
package javaapplication20;

/**
 *
 * @author mwa
 */
public class StringComparison {
    
    public static void main(String[] args) {
        
        String s1 = new String("Hello");
        String s2 = "Hello";
        String s3 = "Hello";
        System.out.println("BOTH STRINGS ARE EQUAL: " + (s1 == s2 && s1 == s3 && s2 == s3 )); //== compares the 2 objects! not the value! 
        
        int i1 = 5;
        int i2 = 5;
        System.out.println("BOTH ints ARE EQUAL: " + (i1 == i2));
        
        Integer i3 = new Integer(5);
        Integer i4 = new Integer(5);
        System.out.println("BOTH Integer ARE EQUAL: " + (i3 == i4));
        
    }
   
}
