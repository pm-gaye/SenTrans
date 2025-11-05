package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.dao.ItineraireDAO;
import com.sentrans.metier.voyage.Itineraire;
import com.sentrans.metier.voyage.Ville;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class ItineraireBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<Itineraire> listDesItineraires;
	
	private List<Itineraire> selection = new ArrayList<>();
	
	private List<Ville> villes;
	
	private List<Integer> selectedVilleDePassageIds;
	
	private Itineraire currentItineraire = new Itineraire();
	private boolean editMode;
	
	@PostConstruct
	public void init() {
		currentItineraire.setVilleArr(new Ville());
		currentItineraire.setVilleDep(new Ville());

		GenericDAO<Itineraire> dao = new GenericDAOImpl<>(Itineraire.class);
		listDesItineraires = dao.findAll();
		GenericDAO<Ville> daoVille = new GenericDAOImpl<>(Ville.class);
		setVilles(daoVille.findAll());
		selectedVilleDePassageIds = new ArrayList<>();
		
//		AgentCompagnie currentAdmin = null;
//		if (loginBean.getConnectedPerson() != null) {
//			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
//		}
//		listDesItineraires = dao.getItinerairesByCompagnie(currentAdmin.getCompagnie().getId());
	}
	
	public void edit(Itineraire itineraire) {

	}
	
	public void detail(Itineraire itineraire) {
		currentItineraire = itineraire;
		currentItineraire = ItineraireDAO.initilizeVillePassages(currentItineraire);
	
		System.out.println("detail button clicked!");
		System.out.println("ville de depart: "+currentItineraire.getVilleDep().getNom());
		System.out.println("ville de Arrivee: "+currentItineraire.getVilleArr().getNom());
		System.out.println("Distance total: "+currentItineraire.getDistancetotal());
		System.out.println("Duree du voyage: "+currentItineraire.getDureetotal());

	}
	public void delete(Itineraire itineraire) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Itineraire it) {
		currentItineraire = it; 
		selectedVilleDePassageIds = new ArrayList<>();
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentItineraire = new Itineraire();
		currentItineraire.setVilleArr(new Ville());
		currentItineraire.setVilleDep(new Ville());
		selectedVilleDePassageIds = new ArrayList<>();
        editMode = false;
	}
	
	public void ajouter() {
		System.out.println("-----------:this is what is edited:----------");
		System.out.println("ville de depart:"+currentItineraire.getVilleDep().getNom());
		System.out.println("ville de arrive:"+currentItineraire.getVilleArr().getNom());
		System.out.println("Distance total:"+currentItineraire.getDistancetotal());
		System.out.println("Duree total:"+currentItineraire.getDureetotal());
		for(Integer i : selectedVilleDePassageIds) System.out.println("ville avec id:"+i);
     
		System.out.println("edit button clicked!");
		
		List<Ville>  selectedVillesPassage = null;
		GenericDAO<Ville> villeDAO = new GenericDAOImpl<>(Ville.class);
		GenericDAO<Itineraire> itineraireDAO = new GenericDAOImpl<>(Itineraire.class);
		selectedVillesPassage = villeDAO.getListOfByIds(selectedVilleDePassageIds);
		currentItineraire.setVillePassages(new HashSet<>(selectedVillesPassage));
		if(!editMode) {
			itineraireDAO.persist(currentItineraire);
			System.out.println("nouveau itinearire ajoutee!");
		}
		else {
			itineraireDAO.update(currentItineraire);
			System.out.println("itinearire mis a jour!");

		}
	}
	
	public void supprimerSelection() {
		
	}

	public List<Itineraire> getListDesItineraires() {
		return listDesItineraires;
	}

	public void setListDesItineraires(List<Itineraire> listDesItineraires) {
		this.listDesItineraires = listDesItineraires;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Itineraire> getSelection() {
		return selection;
	}

	public void setSelection(List<Itineraire> selection) {
		this.selection = selection;
	}

	public Itineraire getCurrentItineraire() {
		return currentItineraire;
	}

	public void setCurrentItineraire(Itineraire currentItineraire) {
		this.currentItineraire = currentItineraire;
	}

	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}

	public List<Ville> getVilles() {
		return villes;
	}

	public void setVilles(List<Ville> villes) {
		this.villes = villes;
	}

	public List<Integer> getSelectedVilleDePassageIds() {
		return selectedVilleDePassageIds;
	}

	public void setSelectedVilleDePassageIds(List<Integer> selectedVilleDePassageIds) {
		this.selectedVilleDePassageIds = selectedVilleDePassageIds;
	}
	
	public String getDeleteButtonText() {
		return selection.size() > 1 ? selection.size()+" choisis" : "supprimer";
	}
	
	public boolean hasSelection() {
		return !this.selection.isEmpty() && this.selection != null;
	}

}
