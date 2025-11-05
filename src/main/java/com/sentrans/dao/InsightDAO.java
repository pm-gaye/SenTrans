package com.sentrans.dao;

import java.io.Serializable;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.sentrans.metier.structure.Compagnie;

import jakarta.faces.context.FacesContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;

public class InsightDAO implements Serializable{
	public static Compagnie GetCompagnieEagerly(int idCompagnie) {
		SessionFactory sessionFactory = (SessionFactory) FacesContext.getCurrentInstance().getExternalContext()
				.getApplicationMap().get("SessionFactory");
		Session session = null;
		Transaction tx = null;
		try {
			session = sessionFactory.openSession();
			tx = session.getTransaction();
			tx.begin();
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<Compagnie> cq = cb.createQuery(Compagnie.class);
			Root<Compagnie> compagnie = cq.from(Compagnie.class);
			cq.where(cb.equal(compagnie.get("id"), idCompagnie));
			compagnie.fetch("agentCompagnies", JoinType.LEFT);
			compagnie.fetch("agences", JoinType.LEFT);
			compagnie.fetch("moyenTransports", JoinType.LEFT);
			compagnie.fetch("voyages", JoinType.LEFT);
//			compagnie.fetch("tickets", JoinType.LEFT);

			cq.select(compagnie);
			return session.createQuery(cq).uniqueResult();

		} catch (HibernateException e) {
			e.printStackTrace();
		} finally {
			session.close();

		}

		return null;

	}
	
	
	
	
	// STATISTICS
	
	// 🔹 Ventes par ssessionaine (année en cours)
	public List<Object[]> getVentesParSemaine(int idCompagnie) {
		SessionFactory sessionFactory = (SessionFactory) FacesContext.getCurrentInstance().getExternalContext()
				.getApplicationMap().get("SessionFactory");
		
        try (Session session = sessionFactory.openSession()) {
            String hql = """
                SELECT week(t.date), COUNT(t.id)
                FROM Ticket t
                WHERE t.voyage.compagnie.id = :idCompagnie
                GROUP BY week(t.date)
                ORDER BY week(t.date)
            """;
            Query<Object[]> query = session.createQuery(hql, Object[].class);
            query.setParameter("idCompagnie", idCompagnie);
            return query.list();
        }
    }

    // 📆 Ventes par mois
    public List<Object[]> getVentesParMois(int idCompagnie) {
    	SessionFactory sessionFactory = (SessionFactory) FacesContext.getCurrentInstance().getExternalContext()
				.getApplicationMap().get("SessionFactory");
        try (Session session = sessionFactory.openSession()) {
        	  String hql = """
                      SELECT month(t.date), COUNT(t.id)
                      FROM Ticket t
                      WHERE t.voyage.compagnie.id = :idCompagnie
                      GROUP BY month(t.date)
                      ORDER BY month(t.date)
                  """;
                  Query<Object[]> query = session.createQuery(hql, Object[].class);
                  query.setParameter("idCompagnie", idCompagnie);
                  return query.list();
        }
    }

    // 📆 Ventes par année
    public List<Object[]> getVentesParAnnee(int idCompagnie) {
    	SessionFactory sessionFactory = (SessionFactory) FacesContext.getCurrentInstance().getExternalContext()
				.getApplicationMap().get("SessionFactory");
        try (Session session = sessionFactory.openSession()) {
        	String hql = """
                    SELECT year(t.date), COUNT(t.id)
                    FROM Ticket t
                    WHERE t.voyage.compagnie.id = :idCompagnie
                    GROUP BY year(t.date)
                    ORDER BY year(t.date)
                """;
                Query<Object[]> query = session.createQuery(hql, Object[].class);
                query.setParameter("idCompagnie", idCompagnie);
                return query.list();
        }
    }
}
