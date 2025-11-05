package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Agence;
import com.sentrans.metier.structure.TypeAgence;
import com.sentrans.metier.structure.TypeCompagnie;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.voyage.Voyage;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class AgenceBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<Agence> listDesAgences;
	
	private List<Agence> selection;
	
	private Agence currentAgence = new Agence();
	private boolean editMode;
	
	AgentCompagnie currentAdmin = null;
	
	public AgenceBean() {
		this.selection  = new ArrayList<>();
	}

	@PostConstruct
	public void init() {
		
		GenericDAO<Agence> dao = new GenericDAOImpl<>(Agence.class);
		
		if (loginBean.getConnectedPerson() != null) {
			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
		}
		listDesAgences = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
	}
	
	public void edit(Agence agence) {
		System.out.println("edit button clicked!");
	}
	
	public void detail(Agence agence) {
		System.out.println("edit button clicked!");
	}
	public void delete(Agence agence) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Agence v) {
		currentAgence = v; 
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentAgence = new Agence();
        editMode = false;
	}
	
	public void ajouter() {
		GenericDAO<Agence> dao = new GenericDAOImpl<>(Agence.class); 
		if (!editMode) {
			TypeCompagnie typeComp = currentAdmin.getCompagnie().getTypeCompagnie();
			TypeAgence typeAgence = null;
			GenericDAO<TypeAgence> daoTypeComp = new GenericDAOImpl<>(TypeAgence.class);

			if (typeComp.getLibelle() == "transport terrestre") {
				 typeAgence = daoTypeComp.findByLibelle("terrestre");
			}
			else if(typeComp.getLibelle() == "transport aerien") {
				 typeAgence = daoTypeComp.findByLibelle("aerien");
			}else {
				 typeAgence = daoTypeComp.findByLibelle("maritime");
			}
			currentAgence.setCompagnie(currentAdmin.getCompagnie());
			currentAgence.setTypeagence(typeAgence);
			dao.persist(currentAgence);
			listDesAgences = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
			
			System.out.println("nouveau agence ajoutee!");
			
		}else {
			dao.update(currentAgence);
			System.out.println("l'agence a ete mis a jour avec success!");

		}
//        System.out.println("valeur de adresse:"+this.currentAgence.getAdresse());
		
	}
	
	public void supprimerSelection() {
		System.out.println("my role is to delete all the agences.");
	}

	public List<Agence> getListDesAgences() {
		return listDesAgences;
	}

	public void setListDesAgences(List<Agence> listDesAgences) {
		this.listDesAgences = listDesAgences;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Agence> getSelection() {
		return selection;
	}

	public void setSelection(List<Agence> selection) {
		this.selection = selection;
	}

	public Agence getCurrentAgence() {
		return currentAgence;
	}

	public void setCurrentAgence(Agence currentAgence) {
		this.currentAgence = currentAgence;
	}

	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}
	
	public boolean hasSelection() {
		return this.selection != null && !this.selection.isEmpty();
	}
	
	public String getDeleteButtonText() {
		return selection.size() > 1 ? selection.size()+" choisis" : "supprimer";
	}
	
	public void details(Voyage v) {
		System.out.println("let's print de details");
	}


}
