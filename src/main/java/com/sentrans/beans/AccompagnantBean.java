package com.sentrans.beans;

import java.io.Serializable;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.users.Voyageur;
import com.sentrans.metier.voyage.Accompagnant;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;


@Named
@ViewScoped
public class AccompagnantBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Inject
	private LoginBean loginBean;
	
	private Accompagnant accompagnant;
	
	public AccompagnantBean() {
		this.accompagnant = new Accompagnant();
	}

	public Accompagnant getAccompagnant() {
		return accompagnant;
	}

	public void setAccompagnant(Accompagnant accompagnant) {
		this.accompagnant = accompagnant;
	}
	
	public void enregistrer() {
		System.out.println("let's save this shit...");
		GenericDAO<Accompagnant> dao = new GenericDAOImpl<>(Accompagnant.class);
		accompagnant.setVoyageur((Voyageur)loginBean.getConnectedPerson());
		dao.persist(accompagnant);
		
	}
	
	

}
