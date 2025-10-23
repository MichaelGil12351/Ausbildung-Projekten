/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part_12;

/**
 *
 * @author mwa
 */
public class Triangule {
    int Triangle( int n )
{
  if ( n == 1 )
    return 1;
  else
    return n + Triangle( n-1 );
}
    public static void main ( String[] args)
  {
    Triangule tri = new Triangule();
    int result = tri.Triangle( 4 );
    System.out.println("Triangle(4) is " + result );
}
}