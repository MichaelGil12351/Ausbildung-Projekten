
package com.mycompany.rezepteaufgabe.Persistence;

import com.mycompany.rezepteaufgabe.Logik.ListOfIngredients;
import com.mycompany.rezepteaufgabe.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;


public class ListOfIngredientsJpaController implements Serializable
{
	public ListOfIngredientsJpaController(EntityManagerFactory emf)
	{
		this.emf = emf;
	}
	public ListOfIngredientsJpaController(){
		emf = Persistence.createEntityManagerFactory("rezeptJPAPU");
	}
	private EntityManagerFactory emf = null;

	public EntityManager getEntityManager()
	{
		return emf.createEntityManager();
	}

	public void create(ListOfIngredients zutatenliste)
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(zutatenliste);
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

	public void edit(ListOfIngredients zutatenliste) throws NonexistentEntityException, Exception
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			zutatenliste = em.merge(zutatenliste);
			em.getTransaction().commit();
		}
		catch (Exception ex)
		{
			String msg = ex.getLocalizedMessage();
			if (msg == null || msg.length() == 0)
			{
				long id = zutatenliste.getId();
				if (findZutatenliste(id) == null)
				{
					throw new NonexistentEntityException("The zutatenliste with id " + id + " no longer exists.");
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
			ListOfIngredients zutatenliste;
			try
			{
				zutatenliste = em.getReference(ListOfIngredients.class, id);
				zutatenliste.getId();
			}
			catch (EntityNotFoundException enfe)
			{
				throw new NonexistentEntityException("The zutatenliste with id " + id + " no longer exists.", enfe);
			}
			em.remove(zutatenliste);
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

	public List<ListOfIngredients> findZutatenlisteEntities()
	{
		return findZutatenlisteEntities(true, -1, -1);
	}

	public List<ListOfIngredients> findZutatenlisteEntities(int maxResults, int firstResult)
	{
		return findZutatenlisteEntities(false, maxResults, firstResult);
	}

	private List<ListOfIngredients> findZutatenlisteEntities(boolean all, int maxResults, int firstResult)
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			cq.select(cq.from(ListOfIngredients.class));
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

	public ListOfIngredients findZutatenliste(long id)
	{
		EntityManager em = getEntityManager();
		try
		{
			return em.find(ListOfIngredients.class, id);
		}
		finally
		{
			em.close();
		}
	}

	public int getZutatenlisteCount()
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			Root<ListOfIngredients> rt = cq.from(ListOfIngredients.class);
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
