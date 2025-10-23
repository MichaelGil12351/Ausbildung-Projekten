
package DanielAufgaben.Sortieralgorithmen;

public class NewClass {
    
    int counter = 0;
   
    public boolean anagramm(String s1, String s2) {
        for(int i = 0; i<s1.length(); i = i + 1) {
            if(s1.charAt(i)==s2.charAt(s2.length()-1-i)) {
                counter = counter +1;
            }
        }
        return counter == s1.length();
    }
 

 
    public static void main(String[]args) {
        NewClass anagramm = new NewClass();
        if(anagramm.anagramm("mehl", "helm")) {
            System.out.println("Wort ist ein Anagramm");
        }else {
            System.out.println("Wort ist kein Anagramm");
        }
    }
}

