package com.mycompany.rezepteaufgabe.Logik;

import com.mycompany.rezepteaufgabe.Persistence.ControlPersistence;
import java.util.ArrayList;
import java.util.List;
import javax.sound.midi.Receiver;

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
            m_ingredentList.setTitel("");  
            m_controlPersis.createListOfIngredient(m_ingredentList); 
        }


		  Ingredient newIngredient = new Ingredient();
		  newIngredient.setName("Salz");
        Ingredient ingredient;
        m_ingredentList.addIngredient(ingredient = new Ingredient(p_einheit, p_name, p_menge, m_ingredentList));

    }

	public void deleteRecipe(int p_id) 
	{
		m_controlPersis.deleteRecipe(p_id);
	}

	public void editRecipe(Recipe m_recipe, String p_titel, String p_description, String p_instruction, String p_image)
	{

	}

	public Recipe findRecipe(int p_id)
	{
		throw new UnsupportedOperationException("Not supported yet."); 
	}

	public List<Recipe> getAllRecipe()
	{
		return m_controlPersis.getRecipes();
	}

	public Recipe getRecipeById(int id) {
    List<Recipe> recipeList = getAllRecipe(); 
    for (Recipe recipe : recipeList) {
        if (recipe.getId() == id) {
            return recipe; 
        }
    }
    return null; 
}

	public void setRating(Recipe p_recipe, int p_rating){

		 p_recipe.setRating(p_rating);
	}

	

public void saveToCreateRecipe(String p_titel, String p_description, String p_instruction, String p_image) {
        Recipe recipe = new Recipe(p_titel, p_description, m_tempInstructionen, m_ingredentList);

		  for (Instructions i : m_tempInstructionen) {
            i.setRecipe(recipe);  
        }
		  recipe.setImagePath(p_image);
        
        m_controlPersis.createRecipe(recipe);

       
        m_tempInstructionen.clear();
    }
}
	

	

