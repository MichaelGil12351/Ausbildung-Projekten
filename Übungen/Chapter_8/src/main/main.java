package main;

import Part_4.*;

/**
 *
 * @author mwa
 */
public class main {

    public static void main(String[] args) {
        //Begrüßungstext hier
        
        //Benutzereingabe hier
        int eingabe = 18;
        //Auswertung benutzereingabe (auswahl des Chapters) hier
        switch (eingabe) {
            case 18:
                Chapter_18.start();
                break;
            case 19:
                Chapter_19.start();
                break;
            default:
                throw new AssertionError();
        }
        
    }
    
}
