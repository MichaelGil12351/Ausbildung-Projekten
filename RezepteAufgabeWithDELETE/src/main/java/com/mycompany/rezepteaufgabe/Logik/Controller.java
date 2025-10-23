package com.mycompany.rezepteaufgabe.Logik;

import com.mycompany.rezepteaufgabe.Persistence.ControlPersistence;
import com.mycompany.rezepteaufgabe.Persistence.exceptions.NonexistentEntityException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Controller
{
	ControlPersistence m_controlPersis = new ControlPersistence();
    ListOfIngredients m_ingredentList;
    private List<Instructions> m_tempInstructionen = new ArrayList<>();


  public void createInstruction(String p_text) {
        Instructions instruction = new Instructions(p_text);
        m_tempInstructionen.add(instruction);
    }

public void createIngredient(String p_einheit, String p_name, int p_menge) {
        if (m_ingredentList == null) {
            m_ingredentList = new ListOfIngredients();
            m_ingredentList.setTitel("");  // Título antes de guardar
            m_controlPersis.createListOfIngredent(m_ingredentList); // Guardar lista antes de ingredientes
        }

        // Crear el ingrediente y asociarlo con la lista de ingredientes
        Ingredient ingredient;
        m_ingredentList.addIngredient(ingredient = new Ingredient(p_einheit, p_name, p_menge, m_ingredentList));

        // Guardar el ingrediente en la base de datos
//        m_controlPersis.createIngredent(ingredient);
    }

	public void deleteRecipe(int p_id) 
	{
		m_controlPersis.deleteRecipe(p_id);
	}

	public void editRecipe(Recipe m_recipe, String p_titel, String p_description, String p_instruction)
	{

	}

	public Recipe findRecipe(int p_id)
	{
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}

	public List<Recipe> getAllRecipe()
	{
		return m_controlPersis.getRecipe();
	}

	public Recipe getRezept(int p_id)
	{
		return m_controlPersis.getRecipee(p_id);
	}

	

public void guardar(String p_titel, String p_description, String p_instruction) {
        Recipe recipe = new Recipe(p_titel, p_description, m_tempInstructionen, m_ingredentList);

		  for (Instructions i : m_tempInstructionen) {
            i.setRecipe(recipe);  
//            m_controlPersis.createInstruction(i);
        }
        // Persistir receta en la base de datos
        m_controlPersis.createRezept(recipe);

        // Asociar la receta a las instrucciones y persistir cada una
        

        // Limpiar las listas temporales después de guardar
        m_tempInstructionen.clear();
    }
}
	

	

