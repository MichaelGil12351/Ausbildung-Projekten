
package com.mycompany.rezepteaufgabe.Persistence.Recipe;

import com.mycompany.rezepteaufgabe.Persistence.Recipe.RecipeDAO;
import com.mycompany.rezepteaufgabe.Persistence.Generic.GenericDAOImpl;
import com.mycompany.rezepteaufgabe.Logik.Recipe;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;


public class RecipeDAOImpl extends GenericDAOImpl<Recipe> implements RecipeDAO
{
	public RecipeDAOImpl(){
		super(Recipe.class);
	}

	@Override
    public List<Recipe> findByTitle(String title) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Recipe> query = em.createQuery(
                "", Recipe.class);
            query.setParameter("title", "%" + title + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

	@Override
	public List<Recipe> getAll()
	{
	 EntityManager em = getEntityManager();
    try {
        return em.createQuery("SELECT r FROM Recipe r", Recipe.class).getResultList();
    } finally {
        em.close();
    }
	}

	@Override
	public Recipe getById(int p_p_id)
	{
		throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
	}
}
