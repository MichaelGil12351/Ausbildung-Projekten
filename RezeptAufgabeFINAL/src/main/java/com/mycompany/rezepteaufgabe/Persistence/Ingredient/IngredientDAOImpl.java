
package com.mycompany.rezepteaufgabe.Persistence.Ingredient;

import com.mycompany.rezepteaufgabe.Persistence.Ingredient.IngredientDAO;
import com.mycompany.rezepteaufgabe.Persistence.Generic.GenericDAOImpl;
import com.mycompany.rezepteaufgabe.Logik.Ingredient;

public class IngredientDAOImpl extends GenericDAOImpl<Ingredient> implements IngredientDAO
{
	public IngredientDAOImpl(){
		super(Ingredient.class);
	}
}
