
package Escuelita;

import java.util.Random;


public class Metodos_Sueltos {
     public static int giveNumber(int minimo, int maximo) {
      Random r1 = new Random();
      return r1.nextInt(minimo, maximo);
    }
}
