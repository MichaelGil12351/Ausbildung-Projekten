
package com.mycompany.rezepteaufgabe.UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Label;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTable;


public class MenuGUI extends javax.swing.JFrame 
{

	public MenuGUI() {
    initComponents();
    setLocationRelativeTo(null); 
    getContentPane().setBackground(new Color(255,255,255));
    

//	 setInfoButtonStyle(JBtnCloseAll);
//	 setInfoButtonStyle(jBtnShowAllRecipes);
//	 setInfoButtonStyle(JBtnAddRecipe);
    ImageIcon icon = new ImageIcon("C:\\Users\\mwa\\Desktop\\Foots\\Unbenannt.PNG");
    Image scaledImage = icon.getImage().getScaledInstance(
        jLabel2.getWidth(), jLabel2.getHeight(), Image.SCALE_SMOOTH
    );
    jLabel2.setIcon(new ImageIcon(scaledImage));
    jLabel2.setText(null); 
}

	public void setInfoButtonStyle(JButton p_button){
	 p_button.setBackground(new Color(23, 162, 184));
    p_button.setForeground(Color.WHITE);
    p_button.setOpaque(true);
    p_button.setBorderPainted(false);
	 p_button.setFont(new Font("Dubai", Font.ITALIC, 14));

	}


	public void setInfoLabelStyle(Label p_label)
	{
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}

	public void setInfoTableStyle(JTable p_table)
	{
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
	@SuppressWarnings("unchecked")
   // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
   private void initComponents()
   {

      JBtnCloseAll = new javax.swing.JButton();
      jBtnShowAllRecipes = new javax.swing.JButton();
      JBtnAddRecipe = new javax.swing.JButton();
      jLayeredPane1 = new javax.swing.JLayeredPane();
      jLabel2 = new javax.swing.JLabel();

      setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
      setBackground(new java.awt.Color(153, 153, 0));

      JBtnCloseAll.setText("BEENDEN");
      JBtnCloseAll.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            JBtnCloseAllActionPerformed(evt);
         }
      });

      jBtnShowAllRecipes.setText("REZEPTE ZEIGEN");
      jBtnShowAllRecipes.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Dialog", 0, 12), new java.awt.Color(102, 102, 0))); // NOI18N
      jBtnShowAllRecipes.setBorderPainted(false);
      jBtnShowAllRecipes.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnShowAllRecipesActionPerformed(evt);
         }
      });

      JBtnAddRecipe.setText("REZEPTE HINZUFÜGEN");
      JBtnAddRecipe.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            JBtnAddRecipeActionPerformed(evt);
         }
      });

      jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\mwa\\Desktop\\Foots\\Unbenannt.PNG")); // NOI18N
      jLabel2.setText("jLabel2");
      jLabel2.setMaximumSize(new java.awt.Dimension(678, 678));
      jLabel2.setPreferredSize(new java.awt.Dimension(657, 612));

      jLayeredPane1.setLayer(jLabel2, javax.swing.JLayeredPane.DEFAULT_LAYER);

      javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
      jLayeredPane1.setLayout(jLayeredPane1Layout);
      jLayeredPane1Layout.setHorizontalGroup(
         jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jLayeredPane1Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
      );
      jLayeredPane1Layout.setVerticalGroup(
         jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jLayeredPane1Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
      );

      javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
      getContentPane().setLayout(layout);
      layout.setHorizontalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
            .addContainerGap(29, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addComponent(jBtnShowAllRecipes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(JBtnAddRecipe, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(JBtnCloseAll, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
            .addComponent(jLayeredPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
      );
      layout.setVerticalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(layout.createSequentialGroup()
            .addGap(33, 33, 33)
            .addComponent(jBtnShowAllRecipes, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(32, 32, 32)
            .addComponent(JBtnAddRecipe, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(35, 35, 35)
            .addComponent(JBtnCloseAll, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
         .addComponent(jLayeredPane1)
      );

      pack();
   }// </editor-fold>//GEN-END:initComponents

   private void JBtnCloseAllActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_JBtnCloseAllActionPerformed
   {//GEN-HEADEREND:event_JBtnCloseAllActionPerformed
      this.dispose();
   }//GEN-LAST:event_JBtnCloseAllActionPerformed

   private void JBtnAddRecipeActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_JBtnAddRecipeActionPerformed
   {//GEN-HEADEREND:event_JBtnAddRecipeActionPerformed
      this.dispose();
		ListOfIngredientsGUI openGui = new ListOfIngredientsGUI();
		openGui.setVisible(true);
		openGui.setLocationRelativeTo(null);
   }//GEN-LAST:event_JBtnAddRecipeActionPerformed

   private void jBtnShowAllRecipesActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnShowAllRecipesActionPerformed
   {//GEN-HEADEREND:event_jBtnShowAllRecipesActionPerformed
      this.dispose();
		DatenGUI datenGUI = new DatenGUI();
		datenGUI.setVisible(true);
		datenGUI.setLocationRelativeTo(null);

   }//GEN-LAST:event_jBtnShowAllRecipesActionPerformed



   // Variables declaration - do not modify//GEN-BEGIN:variables
   private javax.swing.JButton JBtnAddRecipe;
   private javax.swing.JButton JBtnCloseAll;
   private javax.swing.JButton jBtnShowAllRecipes;
   private javax.swing.JLabel jLabel2;
   private javax.swing.JLayeredPane jLayeredPane1;
   // End of variables declaration//GEN-END:variables

	private void setOpaque()
	{
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
}
