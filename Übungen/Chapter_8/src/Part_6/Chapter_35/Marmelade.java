/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part_6.Chapter_35;

/**
 *
 * @author mwa
 */
public class Marmelade {
    // Instanzvariablen
  private String inhalt;   // Art der Frucht im Glas
  private String datum;   // Datum des Abfüllens
  private int menge;       // Menge der Marmelade im Glas


  // Konstruktor
  public Marmelade( String inhalt, String datum, int menge )
  {
    this . inhalt = inhalt;
    this . datum  = datum;
    this . menge  = menge;
  }

  // Methoden
  public boolean istLeer()
  {
    return ( menge <= 0 );
  }

  public void ausgeben()
  {
    System.out.println ( inhalt + "   " +  datum + "   " +  menge + " Gramm." );
  }

  public void auftragen ( int gramm)
  {
    if ( !istLeer() )
    {
      if ( gramm <= menge )
      {
        System.out.println("Auftragen von " + gramm + " Gramm "
            + inhalt );
        menge = menge - gramm;
      }
      else
      {
        System.out.println("Auftragen von  " + menge + " Gramm "
            + inhalt );
        menge =  0;
      }
     }
     else
       System.out.println("Keine Marmelade im Glas!");
  }
}
