
package com.mycompany.rezepteaufgabe.Persistence;

import com.mycompany.rezepteaufgabe.Logik.Ingredient;
import com.mycompany.rezepteaufgabe.Persistence.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;


public class IngredientJpaController implements Serializable
{
	private static final long serialVersionUID = 1L;
	public IngredientJpaController(EntityManagerFactory emf)
	{
		this.emf = emf;
	}
	public IngredientJpaController(){
		emf = Persistence.createEntityManagerFactory("rezeptJPAPU");
	}
	private EntityManagerFactory emf = null;

	public EntityManager getEntityManager()
	{
		return emf.createEntityManager();
	}

	public void create(Ingredient zutat)
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(zutat);
			em.getTransaction().commit();
		}
		finally
		{
			if (em != null)
			{
				em.close();
			}
		}
	}

	public void edit(Ingredient zutat) throws NonexistentEntityException, Exception
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			zutat = em.merge(zutat);
			em.getTransaction().commit();
		}
		catch (Exception ex)
		{
			String msg = ex.getLocalizedMessage();
			if (msg == null || msg.length() == 0)
			{
				long id = zutat.getId();
				if (findZutat(id) == null)
				{
					throw new NonexistentEntityException("The zutat with id " + id + " no longer exists.");
				}
			}
			throw ex;
		}
		finally
		{
			if (em != null)
			{
				em.close();
			}
		}
	}

	public void destroy(long id) throws NonexistentEntityException
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			Ingredient zutat;
			try
			{
				zutat = em.getReference(Ingredient.class, id);
				zutat.getId();
			}
			catch (EntityNotFoundException enfe)
			{
				throw new NonexistentEntityException("The zutat with id " + id + " no longer exists.", enfe);
			}
			em.remove(zutat);
			em.getTransaction().commit();
		}
		finally
		{
			if (em != null)
			{
				em.close();
			}
		}
	}

	public List<Ingredient> findZutatEntities()
	{
		return findZutatEntities(true, -1, -1);
	}

	public List<Ingredient> findZutatEntities(int maxResults, int firstResult)
	{
		return findZutatEntities(false, maxResults, firstResult);
	}

	private List<Ingredient> findZutatEntities(boolean all, int maxResults, int firstResult)
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			cq.select(cq.from(Ingredient.class));
			Query q = em.createQuery(cq);
			if (!all)
			{
				q.setMaxResults(maxResults);
				q.setFirstResult(firstResult);
			}
			return q.getResultList();
		}
		finally
		{
			em.close();
		}
	}

	public Ingredient findZutat(long id)
	{
		EntityManager em = getEntityManager();
		try
		{
			return em.find(Ingredient.class, id);
		}
		finally
		{
			em.close();
		}
	}

	public int getZutatCount()
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			Root<Ingredient> rt = cq.from(Ingredient.class);
			cq.select(em.getCriteriaBuilder().count(rt));
			Query q = em.createQuery(cq);
			return ((Long)q.getSingleResult()).intValue();
		}
		finally
		{
			em.close();
		}
	}

}
