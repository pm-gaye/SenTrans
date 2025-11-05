package com.sentrans.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.voyage.Ticket;
import com.sentrans.metier.voyage.Voyage;
import com.sentrans.utils.MailSender;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;

public class RerservationDAO {
	public List<Voyage> getVoyagesList(int idCompagnie) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		try {
			session = sessionFactory.openSession();
			CriteriaBuilder  criteria = session.getCriteriaBuilder();
			
			CriteriaQuery<Voyage> cq = criteria.createQuery(Voyage.class);
			Root<Voyage> root = cq.from(Voyage.class);
			
			Subquery<Long> subquery = cq.subquery(Long.class);
			Root<Compagnie> CompagnieRoot = subquery.from(Compagnie.class);
			subquery.select(CompagnieRoot.get("id")).where(criteria.equal(CompagnieRoot.get("id"), idCompagnie));
			
			
			cq.select(root).where(root.get("id").in(subquery));
			List<Voyage> results = session.createQuery(cq).getResultList();
			return results; 
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
            
        }
		return null;
	}
	
	public void buyAllTicket(List<Ticket> tickets) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<Long> cq = cb.createQuery(Long.class);
			Root<Ticket> rootTicket = cq.from(Ticket.class);
			for(Ticket t : tickets) {
				session.persist(t);
				session.flush();
				System.out.println("ticket for: "+t.getOwnerName()+" just got persisted!");
				cq.select(cb.count(rootTicket)).where(cb.equal(rootTicket.get("voyage").get("id"), t.getVoyage().getId()));
				Long numberOfTicket = session.createQuery(cq).getSingleResult();
				System.out.println("le nombre de ticket:"+numberOfTicket);
				t.setNumero(numberOfTicket.intValue());
				System.out.println("Numero de voyage mis a jour!");
				session.flush();

			}
			tx.commit();
			System.out.println("Everything is saved!");
			
			StringBuilder sb = new StringBuilder();
			sb.append("Bonjour!, Merci de reserver dans notre compagnie.\n");
			sb.append("Votre numero de ticket:"+tickets.get(0).getNumero());
			sb.append("Acommpagant \n");
			for(Ticket t : tickets) {
				sb.append("Proprietaire: "+t.getOwnerName()+" : Numero Ticket: "+t.getNumero());
			}
			sb.append("Merci d'avance.");
			MailSender.send(tickets.get(0).getVoyageur().getLogin(),
					"Confirmation de Reservation",
					sb.toString());
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
            
        }
	}

}
