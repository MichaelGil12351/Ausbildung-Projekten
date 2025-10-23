
package com.mycompany.rezepteaufgabe.Persistence;

import com.mycompany.rezepteaufgabe.Logik.Instructions;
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


public class InstructionsJpaController implements Serializable
{
	private static final long serialVersionUID = 1L;
	public InstructionsJpaController(EntityManagerFactory emf)
	{
		this.emf = emf;
	}
	public InstructionsJpaController(){
		emf = Persistence.createEntityManagerFactory("rezeptJPAPU");
	}
	private EntityManagerFactory emf = null;

	public EntityManager getEntityManager()
	{
		return emf.createEntityManager();
	}

	public void create(Instructions handlungsanweisungen)
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(handlungsanweisungen);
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

	public void edit(Instructions handlungsanweisungen) throws NonexistentEntityException, Exception
	{
		EntityManager em = null;
		try
		{
			em = getEntityManager();
			em.getTransaction().begin();
			handlungsanweisungen = em.merge(handlungsanweisungen);
			em.getTransaction().commit();
		}
		catch (Exception ex)
		{
			String msg = ex.getLocalizedMessage();
			if (msg == null || msg.length() == 0)
			{
				long id = handlungsanweisungen.getId();
				if (findHandlungsanweisungen(id) == null)
				{
					throw new NonexistentEntityException("The handlungsanweisungen with id " + id + " no longer exists.");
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
			Instructions handlungsanweisungen;
			try
			{
				handlungsanweisungen = em.getReference(Instructions.class, id);
				handlungsanweisungen.getId();
			}
			catch (EntityNotFoundException enfe)
			{
				throw new NonexistentEntityException("The handlungsanweisungen with id " + id + " no longer exists.", enfe);
			}
			em.remove(handlungsanweisungen);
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

	public List<Instructions> findHandlungsanweisungenEntities()
	{
		return findHandlungsanweisungenEntities(true, -1, -1);
	}

	public List<Instructions> findHandlungsanweisungenEntities(int maxResults, int firstResult)
	{
		return findHandlungsanweisungenEntities(false, maxResults, firstResult);
	}

	private List<Instructions> findHandlungsanweisungenEntities(boolean all, int maxResults, int firstResult)
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			cq.select(cq.from(Instructions.class));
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

	public Instructions findHandlungsanweisungen(long id)
	{
		EntityManager em = getEntityManager();
		try
		{
			return em.find(Instructions.class, id);
		}
		finally
		{
			em.close();
		}
	}

	public int getHandlungsanweisungenCount()
	{
		EntityManager em = getEntityManager();
		try
		{
			CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
			Root<Instructions> rt = cq.from(Instructions.class);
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
