/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Part_6.Chapter_35;

/**
 *
 * @author mwa
 */
public class VorratskammerTester {
    

  public static void main ( String[] args )
  {
    Marmelade stachelbeer = new Marmelade( "Stachelbeer", "15.06.22", 6 );
    Marmelade erdbeer     = new Marmelade( "Erdbeer", "30.06.22", 250 );
    Marmelade aprikosen   = new Marmelade( "Aprikosen", "02.09.21", -89 );

    Vorratskammer vorrat = new Vorratskammer( stachelbeer, erdbeer, aprikosen );
    

    vorrat.auswaehlen(1);
    vorrat.auftragen(20);
    vorrat.ausgeben();

    vorrat.auswaehlen(3);
    vorrat.auftragen(30);
    vorrat.ausgeben();
    
   
    
  }
}
