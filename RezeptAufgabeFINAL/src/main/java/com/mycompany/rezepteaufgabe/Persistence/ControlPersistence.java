package com.mycompany.rezepteaufgabe.Persistence;

import com.mycompany.rezepteaufgabe.Persistence.IngredientList.ListOfIngredientsDAOImpl;
import com.mycompany.rezepteaufgabe.Persistence.IngredientList.ListOfIngredientsDAO;
import com.mycompany.rezepteaufgabe.Persistence.Recipe.RecipeDAOImpl;
import com.mycompany.rezepteaufgabe.Persistence.Recipe.RecipeDAO;
import com.mycompany.rezepteaufgabe.Persistence.Instructions.InstructionsDAOImpl;
import com.mycompany.rezepteaufgabe.Persistence.Instructions.InstructionsDAO;
import com.mycompany.rezepteaufgabe.Persistence.Ingredient.IngredientDAOImpl;
import com.mycompany.rezepteaufgabe.Persistence.Ingredient.IngredientDAO;
import com.mycompany.rezepteaufgabe.Logik.Ingredient;
import com.mycompany.rezepteaufgabe.Logik.Instructions;
import com.mycompany.rezepteaufgabe.Logik.ListOfIngredients;
import com.mycompany.rezepteaufgabe.Logik.Recipe;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControlPersistence {

    private final InstructionsDAO instructionsDAO;
    private final RecipeDAO recipeDAO;
    private final IngredientDAO ingredientDAO;
    private final ListOfIngredientsDAO listOfIngredientsDAO;

    public ControlPersistence() {
        this.instructionsDAO = new InstructionsDAOImpl();
        this.recipeDAO = new RecipeDAOImpl();
        this.ingredientDAO = new IngredientDAOImpl();
        this.listOfIngredientsDAO = new ListOfIngredientsDAOImpl();
    }

    
    public void createIngredient(Ingredient p_ingredient) {
        ingredientDAO.create(p_ingredient);
    }

    public void createListOfIngredient(ListOfIngredients p_listOfIngredients) {
        listOfIngredientsDAO.create(p_listOfIngredients);
    }

    public void createInstruction(Instructions p_instructions) {
        instructionsDAO.create(p_instructions);
    }

    public void createRecipe(Recipe p_recipe) {
        recipeDAO.create(p_recipe);
    }

    public void deleteRecipe(int p_id) {
        try {
            recipeDAO.delete(p_id);
        } catch (Exception ex) {
            Logger.getLogger(ControlPersistence.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

	public List<Recipe> getRecipe()
	{
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}

    public List<Recipe> getRecipes() {
        return recipeDAO.getAll();
    }

    public Recipe getRecipeById(int p_id) {
        return recipeDAO.getById(p_id);
    }
}