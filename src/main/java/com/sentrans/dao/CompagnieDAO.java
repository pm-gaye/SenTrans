package com.sentrans.dao;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.users.Poste;
import com.sentrans.metier.users.Profil;
import com.sentrans.metier.users.Role;
import com.sentrans.metier.voyage.Status;
import com.sentrans.utils.AgentUtil;
import com.sentrans.utils.MailSender;
import com.sentrans.utils.PasswordGenerator;
import com.sentrans.utils.SecurityUtil;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.TypedQuery;

public class CompagnieDAO {
	public void persit(Compagnie compagnie, AgentCompagnie agentCompagnie) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;


		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			compagnie.getAgentCompagnies().add(agentCompagnie);
			agentCompagnie.setCompagnie(compagnie);
			session.persist(compagnie);
			
			session.refresh(agentCompagnie);
			String poste = agentCompagnie.getPoste().getLibelle();
			if(poste.length() >= 4) {
				poste = poste.substring(0, 4);
			}
			agentCompagnie.setMatricule(AgentUtil.generateMatricule(poste.toUpperCase(), agentCompagnie.getId()));
			
			MailSender.send(compagnie.getEmail(),
					"Bienvenu dans la plateforme", 
					"bonjour, bienvenu dans la plateforme!"
					+ " gerer votre compagnie en toute securitee  \n"
					);

		    System.out.println("tout s'est bien passee");

			tx.commit();
		}catch (HibernateException e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
	}
	
	public Compagnie FetchCompagnieEagerMode(Compagnie compagnie){
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;
		
		try {
			session = sessionFactory.openSession();
			tx = session.getTransaction();
			tx.begin();
			Compagnie c = session.get(Compagnie.class, compagnie.getId());
			c.getHoraires().size();
			c.getVoyages().size();
			System.out.println("just got a horaires!");
			tx.commit();
			return c;
		}catch(HibernateException ex) {
			ex.printStackTrace();
			tx.rollback();
		}finally {
			session.close();
		}
		
		return null;
		
	}
	
	public static Compagnie getCompagnieEagerly(int idCompagnie){
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;
		
		try {
			session = sessionFactory.openSession();
			tx = session.getTransaction();
			tx.begin();
			
			TypedQuery<Compagnie> query = session.createQuery(
			    "SELECT DISTINCT c " +
			    "FROM Compagnie c " +
			    "LEFT JOIN FETCH c.voyages v " +
			    "LEFT JOIN FETCH v.tickets t " +
			    "WHERE c.id = :compagnieId " +
			    "AND v.status = :status",
			    Compagnie.class
			);

			query.setParameter("compagnieId", idCompagnie);
			query.setParameter("status", Status.ORGANISEE);

			Compagnie compagnie = query.getSingleResult();
			
			return compagnie;
				
		}catch(HibernateException ex) {
			ex.printStackTrace();
			tx.rollback();
		}finally {
			session.close();
		}
		
		return null;
		
	}

}
