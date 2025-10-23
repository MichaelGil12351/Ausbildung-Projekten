package com.mycompany.rezepteaufgabe.UI;

import com.mycompany.rezepteaufgabe.Logik.Controller;
import java.awt.Color;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;

public class ListOfIngredientsGUI extends javax.swing.JFrame
{
	Controller iocontroller = new Controller();
	List<String> m_ingredientes = new ArrayList<>();
	String imagePath;
	Color colorWhite = new Color(255, 255, 255);
	List<JLabel> labels = new ArrayList<JLabel>();
	List<JTable> m_tables = new ArrayList<JTable>();
	List<JButton> m_buttons = new ArrayList<JButton>();

	public ListOfIngredientsGUI()
	{
		// Initialisierung
		initComponents();

		labels = getAllLabels();
		m_tables = getAllTables();
		m_buttons = getAllButtons();

//		StyleUtils.setInfoButtonStyle(m_buttons);
//		StyleUtils.setInfoTableStyle(m_tables);
//		StyleUtils.setInfoLabelStyle(labels);

		setBackgroundStyles();
	}

	private void setBackgroundStyles()
	{

		getContentPane().setBackground(colorWhite);
		jPanelIngredients.setBackground(colorWhite);
		jTableIngredients.setBackground(colorWhite);
	}

	public List<JLabel> getAllLabels()
	{
		return Utils.getAllLabels(this.getContentPane());
	}

	public List<JButton> getAllButtons()
	{
		return Utils.getAllButtons(this.getContentPane());
	}

	public List<JTable> getAllTables()
	{
		return Utils.getAllTables(this.getContentPane());
	}

	@SuppressWarnings("unchecked")
   // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
   private void initComponents()
   {

      jLabel10 = new javax.swing.JLabel();
      jLabel13 = new javax.swing.JLabel();
      jLabel21 = new javax.swing.JLabel();
      jLabelZutaten = new javax.swing.JLabel();
      jLabel11 = new javax.swing.JLabel();
      jLabel12 = new javax.swing.JLabel();
      jLabel14 = new javax.swing.JLabel();
      jTextFieldTitel = new javax.swing.JTextField();
      jTextFieldZubereitung1 = new javax.swing.JTextField();
      jBtnSaveALL = new javax.swing.JButton();
      jBtnZurueck = new javax.swing.JButton();
      jBtnReset = new javax.swing.JButton();
      jPanelIngredients = new javax.swing.JPanel();
      jLabel3 = new javax.swing.JLabel();
      jLabel1 = new javax.swing.JLabel();
      txtName1 = new javax.swing.JTextField();
      txtName2 = new javax.swing.JTextField();
      txtName3 = new javax.swing.JTextField();
      jLabel2 = new javax.swing.JLabel();
      jBtnAddNewIngredient = new javax.swing.JButton();
      jTextFieldBeschreibung = new javax.swing.JTextField();
      jScrollPane1 = new javax.swing.JScrollPane();
      jTableIngredients = new javax.swing.JTable();
      jScrollPane2 = new javax.swing.JScrollPane();
      jTableInstructions = new javax.swing.JTable();
      jBtnAddNewInstructions = new javax.swing.JButton();
      jLabel5 = new javax.swing.JLabel();
      jBtnSearchANewImage = new javax.swing.JButton();
      jTxtFieldImage = new javax.swing.JTextField();
      jBtnImagenSave = new javax.swing.JButton();

      jLabel10.setText("Menge");

      jLabel13.setText("Einheit");

      jLabel21.setText("Name");

      setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
      setPreferredSize(new java.awt.Dimension(1000, 1000));

      jLabelZutaten.setFont(new java.awt.Font("Dubai", 2, 18)); // NOI18N
      jLabelZutaten.setText("Zutaten");

      jLabel11.setFont(new java.awt.Font("Dubai", 2, 18)); // NOI18N
      jLabel11.setText("Titel");
      jLabel11.setPreferredSize(new java.awt.Dimension(35, 35));

      jLabel12.setFont(new java.awt.Font("Dubai", 2, 18)); // NOI18N
      jLabel12.setText("Beschreibung");

      jLabel14.setFont(new java.awt.Font("Dubai", 2, 18)); // NOI18N
      jLabel14.setText("Zubereitung");

      jTextFieldZubereitung1.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jTextFieldZubereitung1ActionPerformed(evt);
         }
      });

      jBtnSaveALL.setText("SPEICHERN");
      jBtnSaveALL.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnSaveALLActionPerformed(evt);
         }
      });

      jBtnZurueck.setText("ZURUCK");
      jBtnZurueck.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnZurueckActionPerformed(evt);
         }
      });

      jBtnReset.setText("ZURÜCKSETZEN");
      jBtnReset.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnResetActionPerformed(evt);
         }
      });

      jLabel3.setFont(new java.awt.Font("Dubai", 2, 14)); // NOI18N
      jLabel3.setText("Menge");

      jLabel1.setFont(new java.awt.Font("Dubai", 2, 14)); // NOI18N
      jLabel1.setText("Einheit");

      txtName1.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            txtName1ActionPerformed(evt);
         }
      });

      txtName2.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            txtName2ActionPerformed(evt);
         }
      });

      jLabel2.setFont(new java.awt.Font("Dubai", 2, 14)); // NOI18N
      jLabel2.setText("Name");

      jBtnAddNewIngredient.setText("OK");
      jBtnAddNewIngredient.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnAddNewIngredientActionPerformed(evt);
         }
      });

      javax.swing.GroupLayout jPanelIngredientsLayout = new javax.swing.GroupLayout(jPanelIngredients);
      jPanelIngredients.setLayout(jPanelIngredientsLayout);
      jPanelIngredientsLayout.setHorizontalGroup(
         jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelIngredientsLayout.createSequentialGroup()
            .addContainerGap(308, Short.MAX_VALUE)
            .addComponent(jBtnAddNewIngredient, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(20, 20, 20))
         .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelIngredientsLayout.createSequentialGroup()
               .addGap(51, 51, 51)
               .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                  .addComponent(txtName1, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGap(18, 18, 18)
               .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                  .addComponent(txtName2, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
               .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                  .addComponent(txtName3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addContainerGap(102, Short.MAX_VALUE)))
      );
      jPanelIngredientsLayout.setVerticalGroup(
         jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelIngredientsLayout.createSequentialGroup()
            .addContainerGap(23, Short.MAX_VALUE)
            .addComponent(jBtnAddNewIngredient)
            .addGap(21, 21, 21))
         .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelIngredientsLayout.createSequentialGroup()
               .addGap(4, 4, 4)
               .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                  .addComponent(jLabel2)
                  .addComponent(jLabel3)
                  .addComponent(jLabel1))
               .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
               .addGroup(jPanelIngredientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                  .addComponent(txtName1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addComponent(txtName2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addComponent(txtName3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
      );

      jTextFieldBeschreibung.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jTextFieldBeschreibungActionPerformed(evt);
         }
      });

      jTableIngredients.setFont(new java.awt.Font("Dubai", 2, 14)); // NOI18N
      jTableIngredients.setModel(new javax.swing.table.DefaultTableModel(
         new Object [][]
         {

         },
         new String []
         {
            "Einheit", "Name", "Menge"
         }
      ));
      jScrollPane1.setViewportView(jTableIngredients);
      if (jTableIngredients.getColumnModel().getColumnCount() > 0)
      {
         jTableIngredients.getColumnModel().getColumn(1).setHeaderValue("Name");
         jTableIngredients.getColumnModel().getColumn(2).setHeaderValue("Menge");
      }

      jTableInstructions.setFont(new java.awt.Font("Dubai", 2, 14)); // NOI18N
      jTableInstructions.setModel(new javax.swing.table.DefaultTableModel(
         new Object [][]
         {

         },
         new String []
         {
            "Anweisungen"
         }
      ));
      jScrollPane2.setViewportView(jTableInstructions);

      jBtnAddNewInstructions.setText("OK");
      jBtnAddNewInstructions.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnAddNewInstructionsActionPerformed(evt);
         }
      });

      jLabel5.setFont(new java.awt.Font("Dubai", 2, 18)); // NOI18N
      jLabel5.setText("Ein Foto hinzufügen");

      jBtnSearchANewImage.setText("...");
      jBtnSearchANewImage.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnSearchANewImageActionPerformed(evt);
         }
      });

      jTxtFieldImage.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jTxtFieldImageActionPerformed(evt);
         }
      });

      jBtnImagenSave.setText("OK");
      jBtnImagenSave.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnImagenSaveActionPerformed(evt);
         }
      });

      javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
      getContentPane().setLayout(layout);
      layout.setHorizontalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(layout.createSequentialGroup()
            .addGap(17, 17, 17)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(layout.createSequentialGroup()
                  .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                     .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextFieldZubereitung1, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnAddNewInstructions, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                     .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addComponent(jTextFieldTitel, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                     .addComponent(jTextFieldBeschreibung, javax.swing.GroupLayout.PREFERRED_SIZE, 447, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                  .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                     .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelZutaten, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(688, 688, 688))
                     .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addGroup(layout.createSequentialGroup()
                              .addGap(39, 39, 39)
                              .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                 .addGroup(layout.createSequentialGroup()
                                    .addComponent(jTxtFieldImage, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jBtnImagenSave, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                                 .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jBtnSearchANewImage, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                 .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)))
                           .addGroup(layout.createSequentialGroup()
                              .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                              .addComponent(jPanelIngredients, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(403, 403, 403))))
               .addGroup(layout.createSequentialGroup()
                  .addGap(235, 235, 235)
                  .addComponent(jBtnZurueck, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(41, 41, 41)
                  .addComponent(jBtnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(48, 48, 48)
                  .addComponent(jBtnSaveALL, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))))
      );
      layout.setVerticalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(layout.createSequentialGroup()
            .addGap(14, 14, 14)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(layout.createSequentialGroup()
                  .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                  .addComponent(jTextFieldTitel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                  .addComponent(jLabel12)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                  .addComponent(jTextFieldBeschreibung, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(32, 32, 32)
                  .addComponent(jLabel14)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                  .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                     .addComponent(jTextFieldZubereitung1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addComponent(jBtnAddNewInstructions))
                  .addGap(18, 18, 18)
                  .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
               .addGroup(layout.createSequentialGroup()
                  .addComponent(jLabelZutaten)
                  .addGap(16, 16, 16)
                  .addComponent(jPanelIngredients, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(28, 28, 28)
                  .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(39, 39, 39)
                  .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                     .addComponent(jLabel5)
                     .addComponent(jBtnSearchANewImage))
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                  .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                     .addComponent(jTxtFieldImage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addComponent(jBtnImagenSave))
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
               .addComponent(jBtnZurueck, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(jBtnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(jBtnSaveALL, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
      );

      pack();
   }// </editor-fold>//GEN-END:initComponents

	private boolean isAllesInOrdnung()
	{
		boolean valid = true;
		Color defaultColor = Color.WHITE;
		jTextFieldTitel.setBackground(defaultColor);
		jTextFieldBeschreibung.setBackground(defaultColor);
		jTextFieldZubereitung1.setBackground(defaultColor);
		jTxtFieldImage.setBackground(defaultColor);

		if (jTextFieldTitel.getText().trim().isEmpty())
		{
			jTextFieldTitel.setBackground(Color.PINK);
			valid = false;
		}

		if (jTextFieldBeschreibung.getText().trim().isEmpty())
		{
			jTextFieldBeschreibung.setBackground(Color.PINK);
			valid = false;
		}
		if (jTableIngredients.getRowCount() == 0)
		{
			JOptionPane.showMessageDialog(null, "Bitte füge mindestens eine Zutat hinzu, bevor du fortfährst.",
        "Zutat fehlt", JOptionPane.ERROR_MESSAGE);
			valid = false;
			if (jTableInstructions.getRowCount() == 0)
			{
				JOptionPane.showMessageDialog(null, "Bitte gib mindestens einen Zubereitungsschritt an.",
            "Anleitung fehlt", JOptionPane.ERROR_MESSAGE);
				valid = false;
			}
		}

		return valid;
	}
   private void jTextFieldZubereitung1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTextFieldZubereitung1ActionPerformed
   {//GEN-HEADEREND:event_jTextFieldZubereitung1ActionPerformed


   }//GEN-LAST:event_jTextFieldZubereitung1ActionPerformed

   private void jBtnResetActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnResetActionPerformed
   {//GEN-HEADEREND:event_jBtnResetActionPerformed
		resetAll();
   }//GEN-LAST:event_jBtnResetActionPerformed
	private void resetAll()
	{
		txtName1.setText("");
		txtName2.setText("");
		txtName3.setText("");
		jTextFieldBeschreibung.setText("");
		jTextFieldTitel.setText("");
		jTextFieldZubereitung1.setText("");
		jTxtFieldImage.setText("");
		resetTable();
	}

	private void resetTable()
	{
		DefaultTableModel model = (DefaultTableModel)jTableIngredients.getModel();
		DefaultTableModel model2 = (DefaultTableModel)jTableInstructions.getModel();

		model.setRowCount(0);
		model2.setRowCount(0);

	}

	private List<String> saveIngredient(String a, String b, int c)
	{
		m_ingredientes.add(a);

		return m_ingredientes;
	}

   private void jBtnSaveALLActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnSaveALLActionPerformed
   {//GEN-HEADEREND:event_jBtnSaveALLActionPerformed

		if (!isAllesInOrdnung())
		{

		}
		else
		{
			/* Save all! */
			String titel = jTextFieldTitel.getText();
			String description = jTextFieldBeschreibung.getText();
			String instruction = jTextFieldZubereitung1.getText();
			String image = jTxtFieldImage.getText();
			iocontroller.saveToCreateRecipe(titel, description, instruction, image);
			resetAll();
			JOptionPane optionpane = new JOptionPane("Die Daten sind gespeichert");
			optionpane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
			JDialog jdialog = optionpane.createDialog("Daten gespeichert");
			jdialog.setAlwaysOnTop(true);
			jdialog.setVisible(true);
		}
   }//GEN-LAST:event_jBtnSaveALLActionPerformed

   private void jTextFieldBeschreibungActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTextFieldBeschreibungActionPerformed
   {//GEN-HEADEREND:event_jTextFieldBeschreibungActionPerformed
		// TODO add your handling code here:
   }//GEN-LAST:event_jTextFieldBeschreibungActionPerformed

   private void txtName2ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtName2ActionPerformed
   {//GEN-HEADEREND:event_txtName2ActionPerformed
		// TODO add your handling code here:
   }//GEN-LAST:event_txtName2ActionPerformed

   private void txtName1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtName1ActionPerformed
   {//GEN-HEADEREND:event_txtName1ActionPerformed
		// TODO add your handling code here:
   }//GEN-LAST:event_txtName1ActionPerformed

   private void jBtnAddNewIngredientActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnAddNewIngredientActionPerformed
   {//GEN-HEADEREND:event_jBtnAddNewIngredientActionPerformed
		int menge = Integer.parseInt(txtName3.getText());

		iocontroller.createIngredient(txtName1.getText(), txtName2.getText(), menge);
		addRowToIngredientsTable();

		//jTable1.add
   }//GEN-LAST:event_jBtnAddNewIngredientActionPerformed

   private void jBtnAddNewInstructionsActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnAddNewInstructionsActionPerformed
   {//GEN-HEADEREND:event_jBtnAddNewInstructionsActionPerformed
		iocontroller.createInstruction(jTextFieldZubereitung1.getText());

		addRowToInstructionsTable();
   }//GEN-LAST:event_jBtnAddNewInstructionsActionPerformed

   private void jBtnZurueckActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnZurueckActionPerformed
   {//GEN-HEADEREND:event_jBtnZurueckActionPerformed
		this.dispose();
		MenuGUI openGui = new MenuGUI();
		openGui.setVisible(true);
		openGui.setLocationRelativeTo(null);
   }//GEN-LAST:event_jBtnZurueckActionPerformed

   private void jBtnSearchANewImageActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnSearchANewImageActionPerformed
   {//GEN-HEADEREND:event_jBtnSearchANewImageActionPerformed
		PutNameFromImageInTheTextField();
   }//GEN-LAST:event_jBtnSearchANewImageActionPerformed

   private void jBtnImagenSaveActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnImagenSaveActionPerformed
   {//GEN-HEADEREND:event_jBtnImagenSaveActionPerformed

		JOptionPane.showMessageDialog(this, "Bild gespeichert!");
   }//GEN-LAST:event_jBtnImagenSaveActionPerformed

   private void jTxtFieldImageActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTxtFieldImageActionPerformed
   {//GEN-HEADEREND:event_jTxtFieldImageActionPerformed
		// TODO add your handling code here:
   }//GEN-LAST:event_jTxtFieldImageActionPerformed

	private void PutNameFromImageInTheTextField()
	{

		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setDialogTitle("Select a picture");
		fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

		int result = fileChooser.showOpenDialog(this);

		if (result == JFileChooser.APPROVE_OPTION)
		{
			File selectedFile = fileChooser.getSelectedFile().getAbsoluteFile();
			imagePath = selectedFile.getAbsolutePath();
			jTxtFieldImage.setText(imagePath);
		}
	}

	private void addRowToIngredientsTable()
	{
		String einheit = txtName1.getText().trim();
		String name = txtName2.getText().trim();
		String menge = txtName3.getText().trim();

		if (!einheit.isEmpty() && !name.isEmpty() && !menge.isEmpty())
		{

			DefaultTableModel model = (DefaultTableModel)jTableIngredients.getModel();
			model.addRow(new Object[]
			{
				einheit, name, menge
			});
			txtName1.setText("");
			txtName2.setText("");
			txtName3.setText("");
		}
		else
		{
			JOptionPane.showMessageDialog(this, "Bitte alle Felder ausfüllen!", "Fehler", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void addRowToInstructionsTable()
	{
		String instruction = jTextFieldZubereitung1.getText().trim();

		if (!instruction.isEmpty())
		{
			DefaultTableModel model = (DefaultTableModel)jTableInstructions.getModel();
			model.addRow(new Object[]
			{
				instruction
			});
			jTextFieldZubereitung1.setText("");
		}
		else
		{
			JOptionPane.showMessageDialog(this, "Bitte alle Felder ausfüllen!", "Fehler", JOptionPane.ERROR_MESSAGE);
		}
	}
   // Variables declaration - do not modify//GEN-BEGIN:variables
   private javax.swing.JButton jBtnAddNewIngredient;
   private javax.swing.JButton jBtnAddNewInstructions;
   private javax.swing.JButton jBtnImagenSave;
   private javax.swing.JButton jBtnReset;
   private javax.swing.JButton jBtnSaveALL;
   private javax.swing.JButton jBtnSearchANewImage;
   private javax.swing.JButton jBtnZurueck;
   private javax.swing.JLabel jLabel1;
   private javax.swing.JLabel jLabel10;
   private javax.swing.JLabel jLabel11;
   private javax.swing.JLabel jLabel12;
   private javax.swing.JLabel jLabel13;
   private javax.swing.JLabel jLabel14;
   private javax.swing.JLabel jLabel2;
   private javax.swing.JLabel jLabel21;
   private javax.swing.JLabel jLabel3;
   private javax.swing.JLabel jLabel5;
   private javax.swing.JLabel jLabelZutaten;
   private javax.swing.JPanel jPanelIngredients;
   private javax.swing.JScrollPane jScrollPane1;
   private javax.swing.JScrollPane jScrollPane2;
   private javax.swing.JTable jTableIngredients;
   private javax.swing.JTable jTableInstructions;
   private javax.swing.JTextField jTextFieldBeschreibung;
   private javax.swing.JTextField jTextFieldTitel;
   private javax.swing.JTextField jTextFieldZubereitung1;
   private javax.swing.JTextField jTxtFieldImage;
   private javax.swing.JTextField txtName1;
   private javax.swing.JTextField txtName2;
   private javax.swing.JTextField txtName3;
   // End of variables declaration//GEN-END:variables
}
