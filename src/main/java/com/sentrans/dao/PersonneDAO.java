package com.sentrans.dao;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.sentrans.metier.users.Personne;
import com.sentrans.utils.SecurityUtil;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class PersonneDAO {
	public Personne findPersonneWithLogin(String login) {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		try {
			session = sessionFactory.openSession();
			CriteriaBuilder  builder = session.getCriteriaBuilder();
			CriteriaQuery<Personne> cq = builder.createQuery(Personne.class);
			Root<Personne> root = cq.from(Personne.class);
			cq.select(root).where(builder.equal(root.get("login"), login));
			Personne personne = session.createQuery(cq).uniqueResult();
			return personne;
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
		return null;
	
	}
	
	public Personne connectPersonne(String login, String psw) {
		Session session = null;
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		try {
			session = sessionFactory.openSession();
			Personne p = findPersonneWithLogin(login);
			if(p != null && SecurityUtil.isPasswordConform(psw, p.getMotdepass())) {
				return p;
			}
			return null;
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
		return null;
	}

}
