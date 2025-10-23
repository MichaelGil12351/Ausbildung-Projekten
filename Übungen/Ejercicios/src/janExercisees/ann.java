/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package janExercisees;

/**
 *
 * @author mwa
 */
    public class ann 
{
    public static void main(String[] args) 
    {
        long start = System.nanoTime();

 

        int i=0;
        int n;
        n=20;
        boolean numberFound = false;
        while(!numberFound)
        {
            i++;
            for (int j = 1; j <= n; j++) 
            {
                if(i%j!=0)
                    break; 
                if(j==n)
                    numberFound = true;
            }

        }
        System.out.println(i);
        //Antwort 232792560
        long ende = System.nanoTime();
        long elapsedTime = ende - start;
        double seconds = (double)elapsedTime / 1_000_000_000.0;
        System.out.println( seconds);
    }
}

