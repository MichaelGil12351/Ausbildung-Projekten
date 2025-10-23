
package com.mycompany.rezepteaufgabe.UI;

import com.mycompany.rezepteaufgabe.Logik.Controller;
import com.mycompany.rezepteaufgabe.Logik.Instructions;
import com.mycompany.rezepteaufgabe.Logik.Recipe;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;


public class DatenGUI extends javax.swing.JFrame 
{
	Controller control = null;
	List<JLabel> labels = new ArrayList<JLabel>();
	List<JTable> m_tables = new ArrayList<JTable>();
	List<JButton> m_buttons = new ArrayList<JButton>();
	public DatenGUI()
	{
		control = new Controller();
		initComponents();
		jPnlDetails.setVisible(false);
		initListe();
		activateListeners();
//		applyStyles();



	}
	public void applyStyles(){
		StyleUtils.setInfoButtonStyle(m_buttons);
      StyleUtils.setInfoTableStyle(m_tables);
      StyleUtils.setInfoLabelStyle(labels);
	}

	public void initListe(){
		labels = getAllLabels();
        m_tables = getAllTables();
        m_buttons = getAllButtons();
	}

	public void activateListeners(){
		addComboBoxListener();

		activeSearchingOfRecipesWithText();
		addTableWithSpecificDetails();
	}

	public List<JLabel> getAllLabels() {
        return Utils.getAllLabels(this.getContentPane());
    }
	public List<JButton> getAllButtons() {
        return Utils.getAllButtons(this.getContentPane());
    }
	public List<JTable> getAllTables() {
       return Utils.getAllTables(this.getContentPane());
    }

	private void addTableWithSpecificDetails(){
			jTableRezepte.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        tableRowClicked(evt);
    } });
	}


	private void activeSearchingOfRecipesWithText(){
		JBtnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchRecipes();
            }
        });
	}

	private void addComboBoxListener() {
    jCmbBoxPortionen.addActionListener(new java.awt.event.ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedPortion = Integer.parseInt(jCmbBoxPortionen.getSelectedItem().toString());
            updateIngredientQuantities(selectedPortion);
        }
    });
}
	private void tableRowClicked2(java.awt.event.MouseEvent evt) {
    int selectedRow = jTableRezepte.getSelectedRow();
    if (selectedRow != -1) {
        // Obtener el objeto Recipe directamente desde la tabla
        Recipe selectedRecipe = (Recipe) jTableRezepte.getValueAt(selectedRow, 2);

        // Setear el título
        lblRezepteTitel.setText(selectedRecipe.getTitel());

        // Formatear instrucciones numeradas
        List<Instructions> instructions = selectedRecipe.getInstructions();
        String anweisungen = IntStream.range(0, instructions.size())
            .mapToObj(i -> (i + 1) + ". " + instructions.get(i).getText())
            .collect(Collectors.joining("\n"));

        // Formatear ingredientes
        String zutaten = selectedRecipe.getListOfIngredients().getIngredientsList()
            .stream()
            .map(i -> i.getMenge() + " " + i.getEinheit() + " " + i.getName())
            .collect(Collectors.joining("\n"));

        // Convertir a HTML con saltos de línea para mostrar en etiquetas
        String formattedAnweisungen = "<html><body style='width: 200px;'>" + anweisungen.replace("\n", "<br>") + "</body></html>";
        String formattedZutaten = "<html><body style='width: 200px;'>" + zutaten.replace("\n", "<br>") + "</body></html>";

        lblRezepteAnweisungen.setText(formattedAnweisungen);
        lblRezepteIngredientsList.setText(formattedZutaten);

        // Mostrar imagen si existe
        if (selectedRecipe.getImagePath() != null && !selectedRecipe.getImagePath().isEmpty()) {
            setRecipeImage(selectedRecipe.getImagePath());
        } else {
            lblFoto.setIcon(null);
            lblFoto.setText("Kein Bild vorhanden");
        }

        jPnlDetails.setVisible(true);
    }
}


	private void tableRowClicked(java.awt.event.MouseEvent evt) {
    int selectedRow = jTableRezepte.getSelectedRow();
    if (selectedRow != -1) {
        String id = jTableRezepte.getValueAt(selectedRow, 0).toString();
        String titel = jTableRezepte.getValueAt(selectedRow, 1).toString();
        String anweisungen = jTableRezepte.getValueAt(selectedRow, 2).toString();
        String zutaten = jTableRezepte.getValueAt(selectedRow, 3).toString();

        
        String formattedAnweisungen = "<html><body style='width: 200px;'>" + anweisungen.replace("\n", "<br>") + "</body></html>";
        String formattedZutaten = "<html><body style='width: 200px;'>" + zutaten.replace("\n", "<br>") + "</body></html>";

        
        lblRezepteTitel.setText(titel);
        lblRezepteAnweisungen.setText(formattedAnweisungen);
        lblRezepteIngredientsList.setText(formattedZutaten);

       
        Recipe selectedRecipe = control.getRecipeById(Integer.parseInt(id));
        if (selectedRecipe.getImagePath() != null && !selectedRecipe.getImagePath().isEmpty()) {
            setRecipeImage(selectedRecipe.getImagePath());
        } else {
            lblFoto.setIcon(null);
            lblFoto.setText("Kein Bild vorhanden");
        }

        
        jPnlDetails.setVisible(true);
    }
}

	 private void searchRecipes() {
    List<Recipe> recipeList = control.getAllRecipe();
    String ingredient = ingredientInput.getText().trim().toLowerCase();
    int quantity = (int) quantityInput.getValue();

    DefaultTableModel model = (DefaultTableModel) jTableRezepte.getModel();
    model.setRowCount(0); 

    for (Recipe recipe : recipeList) {
        boolean matches;

        if (ingredient.isEmpty()) {
           
            matches = true;
        } else {
            
            matches = recipe.hasIngredientWithQuantity(ingredient, quantity);
        }

        if (matches) {
            model.addRow(new Object[]{
                recipe.getId(),
                recipe.getTitel(),
               recipe.getInstructions().stream().map(Instructions::getText).collect(Collectors.joining("\n")),
                recipe.getListOfIngredients().getIngredientsList()
                      .stream()
                      .map(ingredients -> ingredients.getMenge() + " " + ingredients.getEinheit() + " " + ingredients.getName())
                      .collect(Collectors.joining("\n"))
            });
        }
    }
}

private void updateIngredientQuantities(int selectedPortion)
{
    int selectedRow = jTableRezepte.getSelectedRow();
    if (selectedRow != -1) {
        String zutaten = jTableRezepte.getValueAt(selectedRow, 3).toString();

        Recipe selectedRecipe = control.getRecipeById(
            Integer.parseInt(jTableRezepte.getValueAt(selectedRow, 0).toString())
        );

        String updatedIngredients = selectedRecipe.getListOfIngredients().getIngredientsList()
            .stream()
            .map(ingredient -> {
                double newMenge = ingredient.getMenge() * selectedPortion; 
                return newMenge + " " + ingredient.getEinheit() + " " + ingredient.getName();
            })
            .collect(Collectors.joining("<br>"));
        lblRezepteIngredientsList.setText("<html><body style='width: 200px;'>" + updatedIngredients + "</body></html>");
    }
}
private void setRecipeImage(String p_imagePath) {
    File imageFile = new File(p_imagePath);

    if (!imageFile.isAbsolute()) {
        imageFile = new File(System.getProperty("user.dir"), p_imagePath);
    }

    if (!imageFile.exists()) {
        lblFoto.setIcon(null);
        lblFoto.setText("Bild nicht gefunden");
        return;
    }


    ImageIcon originalIcon = new ImageIcon(imageFile.getAbsolutePath());


    Image scaledImage = originalIcon.getImage().getScaledInstance(
        lblFoto.getWidth(),
        lblFoto.getHeight(),
        Image.SCALE_SMOOTH
    );


    ImageIcon scaledIcon = new ImageIcon(scaledImage);

    lblFoto.setIcon(scaledIcon);
    lblFoto.setText(null); 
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
      jBtnZuruck1 = new javax.swing.JButton();
      jPnlDetails = new javax.swing.JPanel();
      lblRezepteTitel = new javax.swing.JLabel();
      lblRezepteIngredientsList = new javax.swing.JLabel();
      lblFoto = new javax.swing.JLabel();
      lblRezepteAnweisungen = new javax.swing.JLabel();
      jLabel2 = new javax.swing.JLabel();
      jCmbBoxPortionen = new javax.swing.JComboBox<>();
      jPnlRating = new javax.swing.JPanel();
      jLabel3 = new javax.swing.JLabel();
      jCmbBoxBewertung = new javax.swing.JComboBox<>();
      jBtnSaveBewertung = new javax.swing.JButton();
      ingredientInput = new javax.swing.JTextField();
      quantityInput = new javax.swing.JSpinner();
      JBtnSearch = new javax.swing.JButton();
      jLabel1 = new javax.swing.JLabel();
      jLabel4 = new javax.swing.JLabel();
      jCmbBoxRatingSearching = new javax.swing.JComboBox<>();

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
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 830, javax.swing.GroupLayout.PREFERRED_SIZE))
      );

      jBtnDelete.setText("Delete");
      jBtnDelete.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnDeleteActionPerformed(evt);
         }
      });

      jBtnZuruck1.setText("Zuruck");
      jBtnZuruck1.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnZuruck1ActionPerformed(evt);
         }
      });

      lblRezepteTitel.setText(" ");

      lblRezepteIngredientsList.setText(" ");

      lblFoto.setText(" ");

      lblRezepteAnweisungen.setText(" ");

      jLabel2.setText("Portionen");

      jCmbBoxPortionen.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jCmbBoxPortionenActionPerformed(evt);
         }
      });

      jLabel3.setText("Bewertung");

      jCmbBoxBewertung.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jCmbBoxBewertungActionPerformed(evt);
         }
      });

      jBtnSaveBewertung.setText("OK");
      jBtnSaveBewertung.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jBtnSaveBewertungActionPerformed(evt);
         }
      });

      javax.swing.GroupLayout jPnlRatingLayout = new javax.swing.GroupLayout(jPnlRating);
      jPnlRating.setLayout(jPnlRatingLayout);
      jPnlRatingLayout.setHorizontalGroup(
         jPnlRatingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPnlRatingLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(jPnlRatingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(jPnlRatingLayout.createSequentialGroup()
                  .addGap(6, 6, 6)
                  .addComponent(jCmbBoxBewertung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                  .addComponent(jBtnSaveBewertung))
               .addComponent(jLabel3))
            .addContainerGap(40, Short.MAX_VALUE))
      );
      jPnlRatingLayout.setVerticalGroup(
         jPnlRatingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPnlRatingLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jLabel3)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(jPnlRatingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
               .addComponent(jCmbBoxBewertung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(jBtnSaveBewertung))
            .addContainerGap(590, Short.MAX_VALUE))
      );

      javax.swing.GroupLayout jPnlDetailsLayout = new javax.swing.GroupLayout(jPnlDetails);
      jPnlDetails.setLayout(jPnlDetailsLayout);
      jPnlDetailsLayout.setHorizontalGroup(
         jPnlDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPnlDetailsLayout.createSequentialGroup()
            .addGap(12, 12, 12)
            .addComponent(lblRezepteTitel, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jLabel2)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(jCmbBoxPortionen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
         .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPnlDetailsLayout.createSequentialGroup()
            .addGroup(jPnlDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addComponent(lblRezepteAnweisungen, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(lblRezepteIngredientsList, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(lblFoto, javax.swing.GroupLayout.DEFAULT_SIZE, 321, Short.MAX_VALUE))
            .addGap(18, 18, 18)
            .addComponent(jPnlRating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
      );
      jPnlDetailsLayout.setVerticalGroup(
         jPnlDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPnlDetailsLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(jPnlDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(jPnlDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                  .addComponent(lblRezepteTitel)
                  .addComponent(jLabel2))
               .addComponent(jCmbBoxPortionen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPnlDetailsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(jPnlDetailsLayout.createSequentialGroup()
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                  .addComponent(jPnlRating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(539, 539, 539))
               .addGroup(jPnlDetailsLayout.createSequentialGroup()
                  .addGap(84, 84, 84)
                  .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                  .addComponent(lblRezepteIngredientsList, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(18, 18, 18)
                  .addComponent(lblRezepteAnweisungen, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
      );

      ingredientInput.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            ingredientInputActionPerformed(evt);
         }
      });

      JBtnSearch.setText("Suchen");
      JBtnSearch.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            JBtnSearchActionPerformed(evt);
         }
      });

      jLabel1.setText("Suchen pro zutaten");

      jLabel4.setText("Suchen pro Bewertungen");

      jCmbBoxRatingSearching.addActionListener(new java.awt.event.ActionListener()
      {
         public void actionPerformed(java.awt.event.ActionEvent evt)
         {
            jCmbBoxRatingSearchingActionPerformed(evt);
         }
      });

      javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
      jPanel1.setLayout(jPanel1Layout);
      jPanel1Layout.setHorizontalGroup(
         jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
               .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addComponent(jBtnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jPnlDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addGap(52, 52, 52)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(jPanel1Layout.createSequentialGroup()
                  .addComponent(jLabel4)
                  .addGap(18, 18, 18)
                  .addComponent(jCmbBoxRatingSearching, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
               .addGroup(jPanel1Layout.createSequentialGroup()
                  .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                     .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(ingredientInput)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(quantityInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(JBtnSearch)
                        .addGap(28, 28, 28))
                     .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                  .addComponent(jLabelRezept, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                  .addComponent(jBtnZuruck1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(131, 131, 131))))
      );
      jPanel1Layout.setVerticalGroup(
         jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(jPanel1Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
               .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                  .addComponent(jLabelRezept, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addComponent(jBtnZuruck1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                  .addComponent(jLabel1)
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                  .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                     .addComponent(ingredientInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addComponent(quantityInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                     .addComponent(JBtnSearch))
                  .addGap(2, 2, 2)))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
               .addGroup(jPanel1Layout.createSequentialGroup()
                  .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                     .addComponent(jLabel4)
                     .addComponent(jCmbBoxRatingSearching, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 95, Short.MAX_VALUE)
                  .addComponent(jPnlDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 692, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGroup(jPanel1Layout.createSequentialGroup()
                  .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 75, Short.MAX_VALUE)
                  .addComponent(jBtnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                  .addGap(18, 18, 18)
                  .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 673, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap())
      );

      javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
      getContentPane().setLayout(layout);
      layout.setHorizontalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
      );
      layout.setVerticalGroup(
         layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
         .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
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

			  message("Löschen war Erflogreich", "Info", "Delete Recipe");
			  loadTable();
		  }
		   else{
		  message("Wähle ein aus", "Error", "Error to delete");
	  }
	  }
	  else{
		  message("hmm", "Error", "Error to delete");
	  }
   }//GEN-LAST:event_jBtnDeleteActionPerformed

   private void jBtnZuruck1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnZuruck1ActionPerformed
   {//GEN-HEADEREND:event_jBtnZuruck1ActionPerformed

    this.dispose();


    MenuGUI openGui = new MenuGUI();
    openGui.setVisible(true);
    openGui.setLocationRelativeTo(null);
   }//GEN-LAST:event_jBtnZuruck1ActionPerformed

   private void jCmbBoxPortionenActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCmbBoxPortionenActionPerformed
   {//GEN-HEADEREND:event_jCmbBoxPortionenActionPerformed
      // TODO add your handling code here:
   }//GEN-LAST:event_jCmbBoxPortionenActionPerformed

   private void jCmbBoxBewertungActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCmbBoxBewertungActionPerformed
   {//GEN-HEADEREND:event_jCmbBoxBewertungActionPerformed
      // TODO add your handling code here:
   }//GEN-LAST:event_jCmbBoxBewertungActionPerformed

   private void jBtnSaveBewertungActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jBtnSaveBewertungActionPerformed
   {//GEN-HEADEREND:event_jBtnSaveBewertungActionPerformed
      int selectedRow = jTableRezepte.getSelectedRow();  // Zeile holen

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Bitte ein Rezept aus der Tabelle auswählen!");
        return;
    }

    int num = jCmbBoxBewertung.getSelectedIndex() + 1; // 1-5 Sterne (Index startet bei 0)

   
    Recipe selectedRecipe = control.getAllRecipe().get(selectedRow);
    control.setRating(selectedRecipe, num);

    JOptionPane.showMessageDialog(this, "Bewertung gespeichert: " + num + " Sterne");
   }//GEN-LAST:event_jBtnSaveBewertungActionPerformed

   private void jCmbBoxRatingSearchingActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCmbBoxRatingSearchingActionPerformed
   {//GEN-HEADEREND:event_jCmbBoxRatingSearchingActionPerformed
      // TODO add your handling code here:
   }//GEN-LAST:event_jCmbBoxRatingSearchingActionPerformed

   private void JBtnSearchActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_JBtnSearchActionPerformed
   {//GEN-HEADEREND:event_JBtnSearchActionPerformed
      // TODO add your handling code here:
   }//GEN-LAST:event_JBtnSearchActionPerformed

   private void ingredientInputActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_ingredientInputActionPerformed
   {//GEN-HEADEREND:event_ingredientInputActionPerformed
      // TODO add your handling code here:
   }//GEN-LAST:event_ingredientInputActionPerformed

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
	private void loadTable() {


    DefaultTableModel tableDatenRecipes = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    String titels[] = {"ID", "Rezept", "Anweisungen", "Zutaten"};
    tableDatenRecipes.setColumnIdentifiers(titels);

    List<Recipe> recipeList = control.getAllRecipe();
   if (recipeList != null) {
        for (Recipe recipe : recipeList) {
            Object[] object = {
                recipe.getId(),
                recipe.getTitel(),
                recipe.getInstructions().stream().map(Instructions::getText).collect(Collectors.joining("\n ")),
                recipe.getListOfIngredients().getIngredientsList()
                      .stream()
                      .map(ingredient -> ingredient.getMenge() + " " + ingredient.getEinheit() + " " + ingredient.getName())
                      .collect(Collectors.joining("\n"))
            };
            tableDatenRecipes.addRow(object);
        }

        
    }
	 fullComboBox(jCmbBoxPortionen, 10);
	 fullComboBox(jCmbBoxBewertung, 5);
	 fullComboBox(jCmbBoxRatingSearching, 5);
    jTableRezepte.setModel(tableDatenRecipes);
}


	@SuppressWarnings("unchecked")
	private void fullComboBox(JComboBox p_box, int p_num){
	for (int i = 1; i <= p_num; i++) {
        p_box.addItem(String.valueOf(i));
    }
}
	

   // Variables declaration - do not modify//GEN-BEGIN:variables
   private javax.swing.JButton JBtnSearch;
   private javax.swing.JTextField ingredientInput;
   private javax.swing.JButton jBtnDelete;
   private javax.swing.JButton jBtnSaveBewertung;
   private javax.swing.JButton jBtnZuruck1;
   private javax.swing.JButton jButton1;
   private javax.swing.JComboBox<String> jCmbBoxBewertung;
   private javax.swing.JComboBox<String> jCmbBoxPortionen;
   private javax.swing.JComboBox<String> jCmbBoxRatingSearching;
   private javax.swing.JLabel jLabel1;
   private javax.swing.JLabel jLabel2;
   private javax.swing.JLabel jLabel3;
   private javax.swing.JLabel jLabel4;
   private javax.swing.JLabel jLabelRezept;
   private javax.swing.JPanel jPanel1;
   private javax.swing.JPanel jPanel2;
   private javax.swing.JPanel jPnlDetails;
   private javax.swing.JPanel jPnlRating;
   private javax.swing.JScrollPane jScrollPane1;
   private javax.swing.JTable jTableRezepte;
   private javax.swing.JLabel lblFoto;
   private javax.swing.JLabel lblRezepteAnweisungen;
   private javax.swing.JLabel lblRezepteIngredientsList;
   private javax.swing.JLabel lblRezepteTitel;
   private javax.swing.JSpinner quantityInput;
   // End of variables declaration//GEN-END:variables

	

}
