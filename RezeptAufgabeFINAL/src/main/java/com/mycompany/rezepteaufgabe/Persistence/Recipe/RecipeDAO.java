
package com.mycompany.rezepteaufgabe.Persistence.Recipe;

import com.mycompany.rezepteaufgabe.Persistence.Generic.GenericDAO;
import com.mycompany.rezepteaufgabe.Logik.IRecipe;
import com.mycompany.rezepteaufgabe.Logik.Recipe;
import java.util.List;


public interface RecipeDAO extends GenericDAO<Recipe>
{
	public List<Recipe> getAll();
	List<Recipe> findByTitle(String title);

	public Recipe getById(int id);

}
