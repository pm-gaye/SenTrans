package com.sentrans.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.sentrans.metier.voyage.Voyage;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class VoyageDAO {
	
//	public void saveVoyage(Voyage v, List<AgentCompagnie> agents, List)
	
	public List<Voyage> getVoyagesByCompagnie(int idCompagnie){
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		try {
			session = sessionFactory.openSession();
			CriteriaBuilder  builder = session.getCriteriaBuilder();
			CriteriaQuery<Voyage> cq = builder.createQuery(Voyage.class);
			Root<Voyage> root = cq.from(Voyage.class);
			cq.select(root).where(builder.equal(root.get("compagnie").get("id"), idCompagnie));
			List<Voyage> list = session.createQuery(cq).getResultList();
			return list;
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return null;
	}

}
