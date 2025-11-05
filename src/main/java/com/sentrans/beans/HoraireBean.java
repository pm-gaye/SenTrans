package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Horaire;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.voyage.Ville;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class HoraireBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<Horaire> listDesHoraires;

	private List<Horaire> selection;
	
	private List<Ville> villes;
	
	private Horaire currentHoraire;
	private boolean editMode; 
	
	AgentCompagnie currentAdmin ;
	GenericDAO<Horaire> dao ;
	
	public HoraireBean() {
		currentHoraire = new Horaire();
		selection = new ArrayList<>();
	}
	@PostConstruct
	public void init() {
		
        dao = new GenericDAOImpl<>(Horaire.class);
		
		if (loginBean.getConnectedPerson() != null) {
			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
		}
		listDesHoraires = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
		currentHoraire.setVilleArr(new Ville());
		currentHoraire.setVilleDep(new Ville());
		GenericDAO<Ville> villeDAO = new GenericDAOImpl<>(Ville.class);
		villes = villeDAO.findAll();
	}
	
	public void edit(Horaire horaire) {
		System.out.println("edit button clicked!");
	}
	
	public void detail(Horaire horaire) {
		System.out.println("edit button clicked!");
	}
	public void delete(Horaire horaire) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Horaire h) {
		currentHoraire = h; 
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentHoraire = new Horaire();
		currentHoraire.setVilleArr(new Ville());
		currentHoraire.setVilleDep(new Ville());
        editMode = false;
	}
	
	public void ajouter() {
       if(editMode) {
    	   dao.update(currentHoraire);
    	   System.out.println("horaire mis a jour!");
       }
       else {
    	   currentHoraire.setCompagnie(currentAdmin.getCompagnie());
    	   dao.persist(currentHoraire);
    	   listDesHoraires = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
    	   
    	   System.out.println("Nouveau horaire mis a jour!");
       }
	}
	
	public void supprimerSelection() {
		
	}

	public List<Horaire> getListDesHoraires() {
		return listDesHoraires;
	}

	public void setListDesHoraires(List<Horaire> listDesHoraires) {
		this.listDesHoraires = listDesHoraires;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Horaire> getSelection() {
		return selection;
	}

	public void setSelection(List<Horaire> selection) {
		this.selection = selection;
	}

	public Horaire getcurrentHoraire() {
		return currentHoraire;
	}

	public void setcurrentHoraire(Horaire currentHoraire) {
		this.currentHoraire = currentHoraire;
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

	public Horaire getCurrentHoraire() {
		return currentHoraire;
	}

	public void setCurrentHoraire(Horaire currentHoraire) {
		this.currentHoraire = currentHoraire;
	}
	
	public String getDeleteButtonText() {
		return selection.size() > 1 ? selection.size()+" choisis" : "supprimer";
	}
	
	public boolean hasSelection() {
		return !this.selection.isEmpty() && this.selection != null;
	}
	
	
	


}
