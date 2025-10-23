package com.mycompany.rezepteaufgabe.Logik;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class ListOfIngredients implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Basic
    private String m_titel;

   @OneToMany(mappedBy = "m_allIngredientsWithTheList", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Ingredient> m_ingredientsList = new ArrayList<>();

    public ListOfIngredients() {}

    public ListOfIngredients(String p_titel) {
        this.m_titel = p_titel;
        this.m_ingredientsList = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        m_ingredientsList.add(ingredient);
        ingredient.setListOfIngredients(this); // Asegura la relación bidireccional
    }

    public void removeIngredient(Ingredient ingredient) {
        m_ingredientsList.remove(ingredient);
        ingredient.setListOfIngredients(null); // Elimina la referencia
    }


    // Métodos getter y setter
    public long getId() {
        return id;
    }

    public void setId(long p_zutaten_ID) {
        this.id = p_zutaten_ID;
    }

    public String getTitel() {
        return m_titel;
    }

    public void setTitel(String p_titel) {
        this.m_titel = p_titel;
    }

	public List<Ingredient> getIngredientsList()
	{
//		for(Ingredient i : m_ingredientsList)
//		{
//			System.out.println(i.getName());
//		}
		return m_ingredientsList;
	}

	public void getNameOfIngredients(){
				for(Ingredient i : m_ingredientsList)
		{
			System.out.println(i.getName());
		}
	}

	public void setIngredientsList(List<Ingredient> p_ingredientsList)
	{
		this.m_ingredientsList = p_ingredientsList;
	}

//	public void addIngredient(Ingredient ingredient) {
//    if (m_ingredientsList == null) {
//        m_ingredientsList = new ArrayList<>();
//    }
//    m_ingredientsList.add(ingredient);
//}
	public void removeAllIngredient(){
		m_ingredientsList.removeAll(getIngredientsList());
	}


}
