package com.sentrans.beans;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.sentrans.dao.CompagnieDAO;
import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.structure.Horaire;
import com.sentrans.metier.voyage.Voyage;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CompagnieDetailBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject 
	private ClientReservationBean clientReservationBean;
	
	private List<Horaire> horaires;

	private Set<Voyage> correspondingVoyages;
	private List<Voyage> organizedTravels;
	
	public List<Horaire> getHoraires() {
		return horaires;
	}
	
	Compagnie selectedCompagnie;
	
	public CompagnieDetailBean() {
		this.setCorrespondingVoyages(new HashSet<>());
	}
	
	@PostConstruct
	public void init(){
		CompagnieDAO dao = new CompagnieDAO();
		selectedCompagnie = dao.FetchCompagnieEagerMode(clientReservationBean.getCurrentCompagnie());
		GenericDAO<Voyage> voyageDAO = new GenericDAOImpl<>(Voyage.class);
		organizedTravels = voyageDAO.getListOfByCompagnieId(selectedCompagnie.getId());
	}

	public void setHoraires(List<Horaire> horaires) {
		this.horaires = horaires;
	}

	public ClientReservationBean getClientReservationBean() {
		return clientReservationBean;
	}

	public void setClientReservationBean(ClientReservationBean clientReservationBean) {
		this.clientReservationBean = clientReservationBean;
	}

	public Compagnie getselectedCompagnie() {
		return selectedCompagnie;
	}

	public void setselectedCompagnie(Compagnie selectedCompagnie) {
		this.selectedCompagnie = selectedCompagnie;
	}
	
	public void prepareReservation() {
		System.out.println("ok it's working!");
	}

	
	public List<Voyage> getOrganizedTravels() {
		return organizedTravels;
	}

	public void setOrganizedTravels(List<Voyage> organizedTravels) {
		this.organizedTravels = organizedTravels;
	}

	public Compagnie getSelectedCompagnie() {
		return selectedCompagnie;
	}

	public void setSelectedCompagnie(Compagnie selectedCompagnie) {
		this.selectedCompagnie = selectedCompagnie;
	}

	public Set<Voyage> getCorrespondingVoyages() {
		return correspondingVoyages;
	}

	public void setCorrespondingVoyages(Set<Voyage> correspondingVoyages) {
		this.correspondingVoyages = correspondingVoyages;
	}
	
	
	
	

}
