
package Recursive;


public class wald {
  
    public static void comer(int a) {
        System.out.println("como algo");
        if(a==1)
        {
            System.out.println("me comi todo");
        } else
        {
         comer(a-1);   
        }
        
    }
    
    public static void main ( String[] args){
        comer(5);
    }
}
//  int Triangle( int N )
//  {
//    if ( N == 1 )
//      return 1;
//    else
//      return N + Triangle( N-1 );
//  }
//}
//
//class TriangleTester
//{
//  public static void main ( String[] args)
//  {
//    Recursion tri = new Recursion();
//    int result = tri.Triangle( 4 );
//    System.out.println("Triangle(4) is " + result );
//  }