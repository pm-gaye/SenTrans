package com.sentrans.dao;

import java.util.Collections;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;

import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.users.AgentVoyage;
import com.sentrans.metier.voyage.Voyage;
import com.sentrans.utils.AgentUtil;
import com.sentrans.utils.MailSender;
import com.sentrans.utils.PasswordGenerator;
import com.sentrans.utils.SecurityUtil;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class AgentDAO {
	
	public void persist(AgentCompagnie agent) {
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx  = session.getTransaction();
			tx.begin();
			String generatedPsw = PasswordGenerator.generatePassword(8);
			agent.setMotdepass(SecurityUtil.HashPassword(generatedPsw));
			session.persist(agent);
			session.refresh(agent);
			String poste = agent.getPoste().getLibelle();
			if(poste.length() >= 4) {
				poste = poste.substring(0, 4);
			}
			agent.setMatricule(AgentUtil.generateMatricule(poste.toUpperCase(), agent.getId()));
			MailSender.send(agent.getLogin(),
					"Confirmation d'inscription",
					"Bonjour, "+agent.getPrenom()+" "+agent.getNom() +"\n"+
					"Bienvenu dans Sentrans, votre matricule est: "+agent.getMatricule()+"\n"+
					"mot de pass de connection est: "+generatedPsw+"\n"
					+"Merci de le Modifier apres avoir connecter connection."
					);
			tx.commit();
		}
		catch(HibernateException ex) {
			ex.printStackTrace();
			tx.rollback();
		}
		finally {
			session.close();
		}
	}
	
	public void update(AgentCompagnie agent) {
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx  = session.getTransaction();
			tx.begin();
			session.merge(agent);
			tx.commit();
		}
		catch(HibernateException ex) {
			ex.printStackTrace();
			tx.rollback();
		}
		finally {
			session.close();
		}
	}
	
	public List<Voyage> getCurrentAgentListVoyage(Integer agentId) {
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
		  session = sessionFactory.openSession();
		  tx = session.beginTransaction();
		  
			Query query = session.createNativeQuery(
					"SELECT * FROM voyage WHERE status = 'ORGANISEE' AND id IN (" +
						    "SELECT idvoyage FROM agentvoy " +
						    "WHERE idagent = :idAgent )",
						    Voyage.class
				);
		
			query.setParameter("idAgent", agentId);
			
			@SuppressWarnings("unchecked")
			List<Voyage> result =  query.getResultList();
			
			return result;
		}
		catch(HibernateException hEx) {
			hEx.printStackTrace();
			tx.rollback();
		}
		finally {
			session.close();
		}
		return Collections.emptyList();
	}
	
	public static boolean validateVoyage(int idVoyage, int idAgent) {
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			MutationQuery query = session.createNativeMutationQuery(
				    "UPDATE agentvoy SET status = 'validee' WHERE idvoyage = :idVoyage and idagent = :idAgent"
				);
				query.setParameter("idVoyage", idVoyage);
				query.setParameter("idAgent", idAgent);

				if (query.executeUpdate() > 0) {
					return true;
				}
		}catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return false;
		}
		finally {
			session.close();
			
		}
		return false;
	}
	
	public static List<Voyage> getEncoursList(int idAgent){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createNativeQuery(
				    "SELECT * FROM voyage WHERE status = 'ENCOURS' AND id IN (" +
				    "SELECT idvoyage FROM agentvoy " +
				    "WHERE idagent = :idAgent AND status = 'validee')",
				    Voyage.class
				);
		
				query.setParameter("idAgent", idAgent);
				
				@SuppressWarnings("unchecked")
				List<Voyage> result =  query.getResultList();
				
				return result;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}
	public static List<Voyage> getAcceptedList(int idAgent){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createNativeQuery(
				    "SELECT * FROM voyage WHERE id IN (" +
				    "SELECT idvoyage FROM agentvoy " +
				    "WHERE idagent = :idAgent AND status = 'validee')",
				    Voyage.class
				);
		
				query.setParameter("idAgent", idAgent);
				
				@SuppressWarnings("unchecked")
				List<Voyage> result =  query.getResultList();
				
				return result;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}
	
	public static List<Voyage> getHistorique(int idAgent){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createNativeQuery(
				    "SELECT * FROM voyage WHERE status = 'TERMINEE' AND id IN (" +
				    "SELECT idvoyage FROM agentvoy " +
				    "WHERE idagent = :idAgent AND status = 'validee')",
				    Voyage.class
				);

				query.setParameter("idAgent", idAgent);
				
				@SuppressWarnings("unchecked")
				List<Voyage> result =  query.getResultList();
				
				return result;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}
	
	public static String agentFindStatus(int idVoyage, int idAgent) {
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<String> cq = cb.createQuery(String.class);
			Root<AgentVoyage> root = cq.from(AgentVoyage.class);
			cq.select(root.get("status")).where(
					cb.and(
							cb.equal(root.get("idAgent"), idAgent),
							cb.equal(root.get("idVoyage"), idVoyage)
							)
					);

			return session.createQuery(cq).getSingleResult();

		}
			catch(HibernateException hiberExep) {
				hiberExep.printStackTrace();
				tx.rollback();
				return  "";
			}
			finally {
				session.close();
				
			}
	}
	
	public static List<AgentCompagnie> getListOfAgentByCompagnieId(int id){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createQuery(
				    "FROM AgentCompagnie a WHERE a.compagnie.id = :compid " +
				    "AND a.poste.id NOT IN (SELECT p.id FROM Poste p WHERE p.libelle = 'admincompagnie')",
				    AgentCompagnie.class
				);
				query.setParameter("compid", id);
				List<AgentCompagnie> agents = query.getResultList();

				
				return agents;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}

	public static List<AgentCompagnie> getListOfControlleursByCompagnieId(int id){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createQuery(
				    "FROM AgentCompagnie a WHERE a.compagnie.id = :compid " +
				    "AND a.poste.libelle = 'controlleur' ",
				    AgentCompagnie.class
				);
				query.setParameter("compid", id);
				List<AgentCompagnie> agents = query.getResultList();

				
				return agents;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}
	
	public static List<AgentCompagnie> getListOfApprentiByCompagnieId(int id){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createQuery(
					 "FROM AgentCompagnie a WHERE a.compagnie.id = :compid " +
							    "AND a.poste.libelle = 'apprenti' ",
				    AgentCompagnie.class
				);
				query.setParameter("compid", id);
				List<AgentCompagnie> agents = query.getResultList();

				
				return agents;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}

	public static List<AgentCompagnie> getListOfChauffeurByCompagnieId(int id){
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			Query query = session.createQuery(
					 "FROM AgentCompagnie a WHERE a.compagnie.id = :compid " +
							    "AND a.poste.libelle = 'chauffeur' ",
				    AgentCompagnie.class
				);
				query.setParameter("compid", id);
				List<AgentCompagnie> agents = query.getResultList();

				
				return agents;
		}
		catch(HibernateException hiberExep) {
			hiberExep.printStackTrace();
			tx.rollback();
			return Collections.emptyList();
		}
		finally {
			session.close();
			
		}
	}


}
