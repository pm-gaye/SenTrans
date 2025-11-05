package com.sentrans.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class FetchListLazilly<T> {
	
	public Class<T> entityClass;
	String property;
	Integer id;
	
	public FetchListLazilly(Class<T> entityClass, String property, Integer id) {
		super();
		this.entityClass = entityClass;
		this.property = property;
		this.id = id;
	}
	
	public List<T> initilize() {
		SessionFactory sessionFactory = (SessionFactory)FacesContext.getCurrentInstance().getExternalContext().getApplicationMap().get("SessionFactory");
		Session session = null;
		try {
			session = sessionFactory.openSession();
			CriteriaBuilder  criteria = session.getCriteriaBuilder();
			CriteriaQuery<T> cq = criteria.createQuery(entityClass);
			Root<T> root = cq.from(entityClass);
			cq.select(root).where(criteria.equal(root.<Integer>get(property), id));
			List<T> results = session.createQuery(cq).getResultList();
			return results; 
			
		}catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
            
        }
		return null;
		
	}
}
