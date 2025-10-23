
public class LiteralTester {

    public static void main(String[] args)
     {
         String str1, str2;
         str1 = "Bo, ";
         str2 = "die Katze ";
         String str3, str4;
         str3 = new String("Fred, ");
         str4 = new String("der Hund");
        String sum1 = str1 + str2;
        String sum2 = str3 + str4;
       
        System.out.println(sum1);
        System.out.println(sum2);
        
        
        if (str1==str2){
            System.out.println("igual");
            
        }
        else 
             System.out.println("no");
        
        
        if (str3.equals(str4)) {
            System.out.println("igual");
        }
        else {
            System.out.println("no");
        }
        
        
        
     }
                           }
