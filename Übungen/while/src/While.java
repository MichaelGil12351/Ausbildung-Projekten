
import java.util.Scanner;




public class While {

  
    public static void main(String[] args) {
    
  Scanner scanner = new Scanner (System.in);
        System.out.println("Multiplikationstabelle von??");
        int num1= scanner.nextInt();
        int num2=1;
        int result=num1*num2;
        
        for (int i=0;i<10;i++){
            System.out.println(+num1+" x "+num2+" = "+result);

            num2++;
            result=num1*num2;
        }
       
    }
    
    
}
