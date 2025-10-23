
package com.mycompany.rezepteaufgabe.UI;

import com.mycompany.rezepteaufgabe.Logik.Controller;
import com.mycompany.rezepteaufgabe.Logik.Recipe;
import com.mycompany.rezepteaufgabe.Persistence.ControlPersistence;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class DatenGUI extends javax.swing.JFrame
{
	Controller control = null;
	public DatenGUI()
	{
		control = new Controller();
		
		initComponents();
		
	}

	
   // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
   private void initComponents()
   {

      jButton1 = new javax.swing.JButton();
      jPanel1 = new javax.swing.JPanel();
      jLabelRezept = new javax.swing.JLabel();
      jPanel2 = new javax.swing.JPanel();
      jScrollPane1 = new javax.swing.JScrollPane();
      jTableRezepte = new javax.swing.JTable();
      jBtnDelete = new javax.swing.JButton();
      jBtnEdit = new javax.swing.JButton();
      jBtnDelete1 = new javax.swing.JButton();

      jButton1.setText("jButton1");

      setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
      addWindowListener(new java.awt.event.WindowAdapter()
      {
         public void windowOpened(java.awt.event.WindowEvent evt)
         {
            formWindowOpened(evt);
         }
      });

      jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

      jLabelRezept.setFont(new java.awt.Font("Eras Light ITC", 0, 48)); // NOI18N
      jLabelRezept.setText("Rezepte");
      jLabelRezept.setMaximumSize(new java.awt.Dimension(45, 45));
      jLabelRezept.setMinimumSize(new java.awt.Dimension(45, 45));
      jLabelRezept.setPreferredSize(new java.awt.Dimension(45, 45));

      jPanel2.setBorder(new javax.swing.border.MatteBorder(null));

      jTableRezepte.setModel(new javax.swing.table.DefaultTableModel(
         new Object [][]
         {

         },
         new String []
         {

         }
      ));
      jScrollPane1.setViewportView(jTableRezepte);

      javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
      jPanel2.setLayout(jPanel2Layout);
      jPanel2Layout.setHorizontalGroup(
         jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPanel2Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 528, Short.MAX_VALUE)
            .addContainerGap())
      );
      jPanel2Layout.setVerticalGroup(
         jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPanel2Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 479, Short.MAX_VALUE)
            .addContainerGap())
      );

      jBtnDelete.setText("Zuruck");
      jBtnDelete.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnDeleteActionPerformed(evt);
         }
      });

      jBtnEdit.setText("edit");
      jBtnEdit.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnEditActionPerformed(evt);
         }
      });

      jBtnDelete1.setText("X");
      jBtnDelete1.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnDelete1ActionPerformed(evt);
         }
      });

      javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
      jPanel1.setLayout(jPanel1Layout);
      jPanel1Layout.setHorizontalGroup(
         jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabelRezept, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(222, 222, 222))
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
               .addComponent(jBtnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(jBtnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(173, Short.MAX_VALUE))
         .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
               .addContainerGap(590, Short.MAX_VALUE)
               .addComponent(jBtnDelete1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addGap(173, 173, 173)))
      );
      jPanel1Layout.setVerticalGroup(
         jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabelRezept, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(33, 33, 33)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addGap(82, 82, 82)
            .addComponent(jBtnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(69, 69, 69)
            .addComponent(jBtnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
         .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
               .addGap(143, 143, 143)
               .addComponent(jBtnDelete1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addContainerGap(401, Short.MAX_VALUE)))
      );

      javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
      getContentPane().setLayout(layout);
      layout.setHorizontalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
      );
      layout.setVerticalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
      );

      pack();
   }// </editor-fold>//GEN-END:initComponents

   private void formWindowOpened(java.awt.event.WindowEvent evt)//GEN-FIRST:event_formWindowOpened
   {//GEN-HEADEREND:event_formWindowOpened
			loadTable();
   }//GEN-LAST:event_formWindowOpened

   private void jBtnDeleteActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnDeleteActionPerformed
   {//GEN-HEADEREND:event_jBtnDeleteActionPerformed
     if(jTableRezepte.getRowCount() > 0)
	  {
		  if(jTableRezepte.getSelectedRow() != -1)
		  {
			  int id = Integer.parseInt(String.valueOf(jTableRezepte.getValueAt( jTableRezepte.getSelectedRow(),0 )));
			  control.deleteRecipe(id);

			  message("Delete was good", "Info", "Delete Recipe");
			  loadTable();
		  }
		   else{
		  message("you have to select one recipe", "Error", "Error to delete");
	  }
	  }
	  else{
		  message("there is nothing to delete", "Error", "Error to delete");
	  }
   }//GEN-LAST:event_jBtnDeleteActionPerformed

   private void jBtnEditActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnEditActionPerformed
   {//GEN-HEADEREND:event_jBtnEditActionPerformed
      if(jTableRezepte.getRowCount() > 0)
	  {
		  if(jTableRezepte.getSelectedRow() != -1)
		  {
			  int id = Integer.parseInt(String.valueOf(jTableRezepte.getValueAt( jTableRezepte.getSelectedRow(),0 )));
			  EditIngredient screenEdit = new EditIngredient(id);
			  screenEdit.setVisible(true);
			  screenEdit.setLocationRelativeTo(null);

		  }
		  else{

		  }
	  }
		else{

		}
   }//GEN-LAST:event_jBtnEditActionPerformed

   private void jBtnDelete1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnDelete1ActionPerformed
   {//GEN-HEADEREND:event_jBtnDelete1ActionPerformed
      // TODO add your handling code here:
   }//GEN-LAST:event_jBtnDelete1ActionPerformed

	public void message(String p_message,String p_type,String p_titel){
				JOptionPane optionpane = new JOptionPane(p_message);
				if(p_type.equals("Info")){
				 optionpane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
				}
				else if(p_type.equals("Error")){
			    optionpane.setMessageType(JOptionPane.ERROR_MESSAGE);

				}
				 JDialog jdialog = optionpane.createDialog(p_titel);
				 jdialog.setAlwaysOnTop(true);
				 jdialog.setVisible(true);
	}
	

   // Variables declaration - do not modify//GEN-BEGIN:variables
   private javax.swing.JButton jBtnDelete;
   private javax.swing.JButton jBtnDelete1;
   private javax.swing.JButton jBtnEdit;
   private javax.swing.JButton jButton1;
   private javax.swing.JLabel jLabelRezept;
   private javax.swing.JPanel jPanel1;
   private javax.swing.JPanel jPanel2;
   private javax.swing.JScrollPane jScrollPane1;
   private javax.swing.JTable jTableRezepte;
   // End of variables declaration//GEN-END:variables

	private void loadTable()
	{
		DefaultTableModel table = new DefaultTableModel(){

		@Override
		public boolean isCellEditable(int row, int column)
		{
			return false;
		}
		};

		List<Recipe> recipeList =control.getAllRecipe();
		
		String titels[] = {"ID","Rezept" , "Anweisungen" , "Zutaten"};
		table.setColumnIdentifiers(titels);

		if(recipeList != null)
		{
			for(Recipe recipe : recipeList)
			{
				Object[] object = {recipe.getId(),recipe.getTitel(), recipe.getBeschreibung(), recipe.getListOfIngredients().getIngredientsList()};

				table.addRow(object);
			}
		}

		jTableRezepte.setModel(table);
	}
}
