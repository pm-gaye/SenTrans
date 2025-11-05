package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Compagnie;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named
@SessionScoped
public class ClientReservationBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Compagnie> listDesCompagnies;
	private Compagnie currentCompagnie ;
	
	public Compagnie getCurrentCompagnie() {
		return currentCompagnie;
	}

	public void setCurrentCompagnie(Compagnie currentCompagnie) {
		this.currentCompagnie = currentCompagnie;
	}

	public ClientReservationBean() {
		listDesCompagnies = new ArrayList<>();
	}
	
	@PostConstruct
	public void init() {
		GenericDAO<Compagnie> dao = new GenericDAOImpl<>(Compagnie.class);
		listDesCompagnies = dao.findAll();
	}

	public List<Compagnie> getListDesCompagnies() {
		return listDesCompagnies;
	}

	public void setListDesCompagnies(List<Compagnie> listDesCompagnies) {
		this.listDesCompagnies = listDesCompagnies;
	}
	
	public String viewCompagnie(Compagnie compagnie) {
		System.out.println("compagnieok");
		this.currentCompagnie = compagnie;
		return "reserver/compagnie.xhtml?faces-redirect=true";
	}
	

}
