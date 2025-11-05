package com.sentrans.dao;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.voyage.Accompagnant;
import com.sentrans.metier.voyage.Ticket;
import com.sentrans.metier.voyage.Ville;
import com.sentrans.metier.voyage.Voyage;
import com.sentrans.utils.MailSender;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class ReservationDAO {
	
	public void persit(Ticket ticket) {
	
			SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
			Transaction tx = null;
			Session session = null;
			try {
				session = sessionFactory.openSession();
				tx = session.beginTransaction();
				session.persist(ticket);
				session.flush();
				CriteriaBuilder cb = session.getCriteriaBuilder();
				CriteriaQuery<Long> cq = cb.createQuery(Long.class);
				Root<Ticket> t = cq.from(Ticket.class);
				cq.select(cb.count(t)).where(cb.equal(t.get("voyage").get("id"), ticket.getVoyage().getId()));
				Long numberOfTicket = session.createQuery(cq).getSingleResult();
				System.out.println("le nombre de ticket:"+numberOfTicket);
				ticket.setNumero(numberOfTicket.intValue());
				System.out.println("Numero de voyage mis a jour!");
//				System.out.println("this voyageur is save success!");
				tx.commit();
			}catch (HibernateException e) {
	            if (tx != null) tx.rollback();
	            e.printStackTrace();
	        } finally {
	            session.close();
	       
		}
	}
	public void setNumero(Ticket ticket) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.getTransaction();
			tx.begin();
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<Long> cq = cb.createQuery(Long.class);
			Root<Ticket> t = cq.from(Ticket.class);
			cq.select(cb.count(t)).where(cb.equal(t.get("voyage").get("id"), ticket.getVoyage().getId()));
			Long numberOfTicket = session.createQuery(cq).getSingleResult();
			System.out.println("le nombre de ticket:"+numberOfTicket);
			ticket.setNumero(numberOfTicket.intValue());
			System.out.println("Numero de voyage mis a jour!");
		}
		catch(HibernateException ex) {
			ex.printStackTrace();
			tx.rollback();
		}
		finally {
			session.close();
		}
	}
	
	public static List<Ticket> getTicketsByIdVoyage(int idVoyage) {

		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		Session session = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<Ticket> cq = cb.createQuery(Ticket.class);
			Root<Ticket> t = cq.from(Ticket.class);
			cq.select(t).where(cb.equal(t.get("voyage").get("id"), idVoyage));
			return session.createQuery(cq).getResultList();
			
			
		}catch (HibernateException e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
       
	}
		return null;
	}

	public static List<Accompagnant> getVoyageurAccompagnants(int idVoyageur){

		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		Session session = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<Accompagnant> cq = cb.createQuery(Accompagnant.class);
			Root<Accompagnant> acc = cq.from(Accompagnant.class);
			cq.select(acc).where(cb.equal(acc.get("voyageur").get("id"), idVoyageur));
			return session.createQuery(cq).getResultList();
			
			
		}catch (HibernateException e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
       
	}
		return Collections.emptyList();
	}
	
	public static void buyAllTicket(List<Ticket> tickets) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			CriteriaBuilder cb = session.getCriteriaBuilder();
	
			for(Ticket t : tickets) {
				session.persist(t);
				session.flush();
				System.out.println("ticket for: "+t.getOwnerName()+" just got persisted!");

				CriteriaQuery<Long> cq = cb.createQuery(Long.class);
				Root<Ticket> rootTicket = cq.from(Ticket.class);
				
				cq.select(cb.count(rootTicket))
				.where(cb.equal(rootTicket.get("voyage").get("id"), t.getVoyage().getId()));
				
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
			sb.append("Votre numero de ticket: "+tickets.get(0).getNumero()+"\n");
			sb.append("Acommpagants: \n");
			int index = 0;
			for(Ticket t : tickets) {
				if( index == 0) {
					index++;
					continue;
				}
				sb.append("Proprietaire: "+t.getOwnerName()+" : Numero Ticket: "+t.getNumero()+"\n");
				index++;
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
	
	public static List<Voyage> getCorrespondingCompagnies(Ville depart, Ville arr, LocalDate dateDep) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			TypedQuery<Voyage> query = session.createQuery(
				    "SELECT v " +
				    "FROM Voyage v " +
				    "JOIN v.itineraire i " +
				    "WHERE i.villeDep = :villeDep " +
				    "AND i.villeArr = :villeArr " +
				    "AND v.dateDepart = :dateDepart",
				    Voyage.class
				);

				query.setParameter("villeDep", depart);
				query.setParameter("villeArr", arr);
				query.setParameter("dateDepart", dateDep);



			return query.getResultList();
			
	}catch(HibernateException ex) {
		ex.printStackTrace();
		tx.rollback();
	}finally {
		session.close();
	}
	
		
	return Collections.emptyList();

	}
	
}
