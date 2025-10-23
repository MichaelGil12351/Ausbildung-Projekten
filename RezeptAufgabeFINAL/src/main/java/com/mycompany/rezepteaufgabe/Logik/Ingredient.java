package com.mycompany.rezepteaufgabe.Logik;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Ingredient implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Basic
    private String m_einheit;
    private String m_name;
    private int m_menge;
	@ManyToOne
	@JoinColumn(name = "lista_ingredientesCREATEJPA_id", nullable = false)
	private ListOfIngredients m_allIngredientsWithTheList;

    public Ingredient() {}

    public Ingredient(String p_einheit, String p_name, int p_menge, ListOfIngredients p_listOfIngredients) {
        m_einheit = p_einheit;
        m_name = p_name;
        m_menge = p_menge;
		  m_allIngredientsWithTheList = p_listOfIngredients;
    }

	public long getId()
	{
		return id;
	}

	public void setID(long p_zutat_ID)
	{
		this.id = p_zutat_ID;
	}

	public String getEinheit()
	{
		return m_einheit;
	}

	public void setEinheit(String p_einheit)
	{
		this.m_einheit = p_einheit;
	}

	public String getName()
	{
		return m_name;
	}

	public void setName(String p_name)
	{
		this.m_name = p_name;
	}

	public int getMenge()
	{
		return m_menge;
	}

	public void setMenge(int p_menge)
	{
		this.m_menge = p_menge;
	}
	public ListOfIngredients getListOfIngredients()
	{
		return m_allIngredientsWithTheList;
	}

	public void setListOfIngredients(ListOfIngredients p_listOfIngredients)
	{
		this.m_allIngredientsWithTheList = p_listOfIngredients;
	}

	@Override
	public String toString()
	{
		return "Zutat{" + "id=" + id + ", m_einheit=" + m_einheit + ", m_name=" + m_name + ", m_menge=" + m_menge + '}';
	}





}
