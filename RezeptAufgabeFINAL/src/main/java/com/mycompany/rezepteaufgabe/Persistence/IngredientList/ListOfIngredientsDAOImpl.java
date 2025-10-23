
package com.mycompany.rezepteaufgabe.Persistence.IngredientList;

import com.mycompany.rezepteaufgabe.Persistence.IngredientList.ListOfIngredientsDAO;
import com.mycompany.rezepteaufgabe.Persistence.Generic.GenericDAOImpl;
import com.mycompany.rezepteaufgabe.Logik.ListOfIngredients;


public class ListOfIngredientsDAOImpl extends GenericDAOImpl<ListOfIngredients> implements ListOfIngredientsDAO
{
	public ListOfIngredientsDAOImpl(){
		super(ListOfIngredients.class);
	}
}
