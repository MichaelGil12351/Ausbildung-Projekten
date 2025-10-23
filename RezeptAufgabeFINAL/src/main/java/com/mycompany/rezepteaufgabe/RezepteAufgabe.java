
package com.mycompany.rezepteaufgabe;
import com.mycompany.rezepteaufgabe.UI.MenuGUI;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.UnsupportedLookAndFeelException;

public class RezepteAufgabe {

    public static void main(String[] args) 
	 {
//		 for(LookAndFeelInfo laInfo : UIManager.getInstalledLookAndFeels()){
//			 System.out.println(laInfo.getClassName());
//		 }

		 try
		 {
			 UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");

		 }
		 catch (ClassNotFoundException ex)
		 {
			 Logger.getLogger(RezepteAufgabe.class.getName()).log(Level.SEVERE, null, ex);
		 }
		 catch (InstantiationException ex)
		 {
			 Logger.getLogger(RezepteAufgabe.class.getName()).log(Level.SEVERE, null, ex);
		 }
		 catch (IllegalAccessException ex)
		 {
			 Logger.getLogger(RezepteAufgabe.class.getName()).log(Level.SEVERE, null, ex);
		 }
		 catch (UnsupportedLookAndFeelException ex)
		 {
			 Logger.getLogger(RezepteAufgabe.class.getName()).log(Level.SEVERE, null, ex);
		 }

		MenuGUI par = new MenuGUI();
		par.setVisible(true);
		par.setLocationRelativeTo(null);
    }
}
