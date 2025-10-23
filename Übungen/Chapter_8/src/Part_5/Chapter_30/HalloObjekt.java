/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part_5.Chapter_30;


public class HalloObjekt {
    String s1= "Hallo";

    
    public HalloObjekt(String s1) {
        this.s1 = s1;                                                                                                                       
    }
    
    public void show () {
        for (int i = 0; i < 5; i++) {
            System.out.println(s1);
        }
        
        
        }
    
    public void gutenMorgen() {
            System.out.println("Guten Morgen welt");
    }
    
    public void gutenAbend(){
        System.out.println("Guten Abend Welt");
    }
}
