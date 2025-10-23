
package com.mycompany.rezepteaufgabe.Persistence;

import com.mycompany.rezepteaufgabe.Logik.Ingredient;
import com.mycompany.rezepteaufgabe.Logik.Instructions;
import com.mycompany.rezepteaufgabe.Logik.ListOfIngredients;
import com.mycompany.rezepteaufgabe.Logik.Recipe;
import java.util.List;


public class ControlPersistence
{
	InstructionsJpaController instructionsJAPController = new InstructionsJpaController();
	RecipeJpaController recipeJPA = new RecipeJpaController();
	IngredientJpaController ingredientJPA = new IngredientJpaController();
	ListOfIngredientsJpaController listOfIngredientsJPA = new ListOfIngredientsJpaController();

	public void createIngredent(Ingredient p_ingredient)
	{
		ingredientJPA.create(p_ingredient);
	}

	public void createListOfIngredent(ListOfIngredients p_listOfIngredients)
	{
		listOfIngredientsJPA.create(p_listOfIngredients);
		
	}

	public void createInstruction(Instructions p_instructions){
		instructionsJAPController.create(p_instructions);
	}
	public void createRezept(Recipe p_rezept)
	{
		recipeJPA.create(p_rezept);
	}


}
