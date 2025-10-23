package com.mycompany.rezepteaufgabe.Logik;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Recipe implements  Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
	 private int rating;
	 private int menge;
	 private String imagePath;
    private String m_titel;
    private String m_beschreibung;
    private int m_portionen;



    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Instructions> instructions = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "list_of_ingredients_id")
    private ListOfIngredients listOfIngredients;

  public Recipe(){
	  
  }
    public Recipe(String p_titel, String p_beschreibung) {
	 m_titel =p_titel;
	 m_beschreibung = p_beschreibung;

	 }

	 public Recipe( String p_titel, String p_beschreibung, List<Instructions> p_instruction, ListOfIngredients p_list) {
        m_titel = p_titel;
        m_beschreibung = p_beschreibung;
		  listOfIngredients = p_list;
		  instructions = p_instruction;
    }

	public void setRating(int p_rating)
	{
		this.rating = p_rating;
	}

    public long getId() {
        return id;
    }

    public void setID(long p_rezept_ID) {
        this.id = p_rezept_ID;
    }

	public Object getRating()
	{
		return rating;
	}

    public String getTitel() {
        return m_titel;
    }

    public void setTitel(String p_titel) {
        this.m_titel = p_titel;
    }

    public String getBeschreibung() {
        return m_beschreibung;
    }

    public void setBeschreibung(String p_beschreibung) {
        this.m_beschreibung = p_beschreibung;
    }

    public int getPortionen() {
        return m_portionen;
    }

    public void setPortionen(int p_portionen) {
        this.m_portionen = p_portionen;
    }

	public List<Instructions> getInstructions()
	{

		return instructions;
	}

	public void setInstructions(List<Instructions> p_instructions)
	{
		this.instructions = p_instructions;
	}

	public ListOfIngredients getListOfIngredients()
	{
		return listOfIngredients;
	}

	public void setListOfIngredients(ListOfIngredients p_listOfIngredients)
	{
		this.listOfIngredients = p_listOfIngredients;
	}

	public int getMenge()
	{
		return menge;
	}

	public void setMenge(int p_menge)
	{
		this.menge = p_menge;
	}

public boolean hasIngredientWithQuantity(String ingredient, int quantity) {
    for (Ingredient ing : listOfIngredients.getIngredientsList()) {
        if (ing.getName().equalsIgnoreCase(ingredient) && ing.getMenge()>= quantity) {
            return true;
        }
    }
    return false;
}
public String getImagePath()
	{
		return imagePath;
	}

	public void setImagePath(String p_imagePath)
	{
		this.imagePath = p_imagePath;
	}
}
