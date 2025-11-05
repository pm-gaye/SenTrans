package com.sentrans.dao;

import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.sentrans.metier.voyage.Itineraire;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;

public class ItineraireDAO {
	
	public static Itineraire initilizeVillePassages(Itineraire itineraire) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;
		try {
 			  	session = sessionFactory.openSession();
 			  	tx = session.getTransaction();
 			  	tx.begin();
 			  	CriteriaBuilder cb = session.getCriteriaBuilder();
 			  	CriteriaQuery<Itineraire> cq = cb.createQuery(Itineraire.class);
 			    Root<Itineraire> i = cq.from(Itineraire.class);
 			    cq.where(cb.equal(i.get("id"), itineraire.getId()));
 			    i.fetch("villePassages", JoinType.LEFT);
 			  	cq.select(i);
 			  	itineraire = session.createQuery(cq).uniqueResult();
 			  	return itineraire;
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } 
		finally {
            session.close();
           
            
        }
		
		return null;

	}

}
