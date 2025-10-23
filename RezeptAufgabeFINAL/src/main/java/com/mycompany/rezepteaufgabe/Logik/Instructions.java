package com.mycompany.rezepteaufgabe.Logik;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
public class Instructions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "recipe_ID", nullable = false)
    private Recipe recipe;

    @Column(name = "M_TEXT")
    private String m_text;

    public Instructions() {
    }
	 public Instructions(String p_text) {
        this.m_text = p_text;
		  recipe = getRecipe();
    }
	public Recipe getRecipe()
	{
		return recipe;
	}

	public void setRecipe(Recipe p_recipe)
	{
		this.recipe = p_recipe;
	}

    

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getText() {
        return m_text;
    }

    public void setText(String p_text) {
        this.m_text = p_text;
    }
}