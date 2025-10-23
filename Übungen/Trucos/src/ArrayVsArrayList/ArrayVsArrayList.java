
package ArrayVsArrayList;

import java.util.ArrayList;
import java.util.Arrays;


public class ArrayVsArrayList {
    
    
    public static void main(String[] args) {
        
        
        // [0] [1] [2] [3] 
        
        String [] friends = {"John","wangouqiu","Michael","Felix"};
        
        ArrayList<String> friendsArrayList = new ArrayList<>(Arrays.asList("John","Daniel","Michael","Felix"));
        
        // Get element
        System.out.println(friends[3]);      
        System.out.println(friendsArrayList.get(3));
       
        
        
        //Get size
        System.out.println(friends.length);
        System.out.println(friendsArrayList.size());
        
        
        //Add an element
        //You cant do that with Arrays :( 
        friendsArrayList.add("jose");                                                   // con add podemos sumar un nuevo elemento a nuestra lista infinita
        System.out.println(friendsArrayList.get(4));
        
        //set an element
        friends[0] = "Carl";
        System.out.println(friends[0] ); 
        friendsArrayList.set(1, "An");                                        //con set, podemos modificar un valor en la linea que este
        System.out.println(friendsArrayList.get(1));      
        
        
        //Remove an element 
        //cant do this with Arrays
        friendsArrayList.remove(1);                                                 //si borramos el 1, el que era el numero 2 ahora es el uno
        
        
        
        //Print
        System.out.println(friends);                                                    //printing Arrays is pretty uselles, en cambio ArrayLists works perfectly
        System.out.println(friendsArrayList);
       
        
    }
}
