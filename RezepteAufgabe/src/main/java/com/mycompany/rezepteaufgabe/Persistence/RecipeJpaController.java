
package com.mycompany.rezepteaufgabe.Persistence;

import com.mycompany.rezepteaufgabe.Logik.Recipe;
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


public class RecipeJpaController implements Serializable
{
	public RecipeJpaController(EntityManagerFactory emf)
	{
		this.emf = emf;
	}

	public RecipeJpaController(){
		emf = Persistence.createEntityManagerFactory("rezeptJPAPU");
	}
	private EntityManagerFactory emf = null;

	public EntityManager getEntityManager()
	{
		return emf.createEntityManager();
	}

	public void create(Recipe rezept)
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(rezept);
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

	public void edit(Recipe rezept) throws NonexistentEntityException, Exception
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			rezept = em.merge(rezept);
			em.getTransaction().commit();
		}
		catch (Exception ex)
		{
			String msg = ex.getLocalizedMessage();
			if (msg == null || msg.length() == 0)
			{
				long id = rezept.getId();
				if (findRezept(id) == null)
				{
					throw new NonexistentEntityException("The rezept with id " + id + " no longer exists.");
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
			Recipe rezept;
			try
			{
				rezept = em.getReference(Recipe.class, id);
				rezept.getId();
			}
			catch (EntityNotFoundException enfe)
			{
				throw new NonexistentEntityException("The rezept with id " + id + " no longer exists.", enfe);
			}
			em.remove(rezept);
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

	public List<Recipe> findRezeptEntities()
	{
		return findRezeptEntities(true, -1, -1);
	}

	public List<Recipe> findRezeptEntities(int maxResults, int firstResult)
	{
		return findRezeptEntities(false, maxResults, firstResult);
	}

	private List<Recipe> findRezeptEntities(boolean all, int maxResults, int firstResult)
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			cq.select(cq.from(Recipe.class));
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

	public Recipe findRezept(long id)
	{
		EntityManager em = getEntityManager();
		try
		{
			return em.find(Recipe.class, id);
		}
		finally
		{
			em.close();
		}
	}

	public int getRezeptCount()
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			Root<Recipe> rt = cq.from(Recipe.class);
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
