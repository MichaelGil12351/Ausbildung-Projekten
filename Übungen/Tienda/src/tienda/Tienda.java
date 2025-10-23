
package tienda;

import java.util.Scanner;


public class Tienda {

    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double [] ventas = new double[2];
        System.out.println("Seleccione el numero de ventas del mes ");
        double ventaTotal;
        for (int i = 0; i < ventas.length ; i++) {
            System.out.println("Venta n "+ (i+1));
           ventas [i]= sc.nextDouble();
           ventaTotal= ventas [i];
        }
        System.out.println("El total de las ventas fueron: ");
    }
    
}
