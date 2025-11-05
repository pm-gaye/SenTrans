package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.structure.TypeCompagnie;
import com.sentrans.metier.users.Personne;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CompagnieBean implements Serializable{

	private static final long serialVersionUID = 1L;
	@Inject
	private LoginBean loginBean;
	
	private List<Compagnie> listDesCompagnies;
	
	private List<Compagnie> selection;
	
	List<TypeCompagnie> typeCompagnies;
	
	private Compagnie currentCompagnie;
	private boolean editMode;
	private Personne currentAdmin;
	private GenericDAO<Compagnie> dao ;
	
	public CompagnieBean() {
		currentCompagnie = new Compagnie();
		selection = new ArrayList<>();
	}
	
	@PostConstruct
	public void init() {
        dao = new GenericDAOImpl<>(Compagnie.class);
        listDesCompagnies = dao.findAll();
	}
	
	public void edit(Compagnie compagnie) {
		System.out.println("edit button clicked!");
	}
	
	public void detail(Compagnie compagnie) {
		System.out.println("edit button clicked!");
		
	}
	public void delete(Compagnie compagnie) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Compagnie v) {
		currentCompagnie = v; 
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentCompagnie = new Compagnie();
        editMode = false;
	}
	
	public void ajouter() {
      if(editMode) {
    	  dao.update(currentCompagnie);
    	  System.out.println("compagnie mis a jour avec success");
      }
      else {
    	  dao.persist(currentCompagnie);
    	  listDesCompagnies = dao.findAll();
    	  System.out.println("nouveau compagnie ajoutee");
      }
      
		
	}
	
	public void supprimerSelection() {
		
	}

	public List<Compagnie> getListDesCompagnies() {
		return listDesCompagnies;
	}

	public void setListDesCompagnies(List<Compagnie> listDesCompagnies) {
		this.listDesCompagnies = listDesCompagnies;
	}
	
	

	public List<TypeCompagnie> getTypeCompagnies() {
		return typeCompagnies;
	}

	public void setTypeCompagnies(List<TypeCompagnie> typeCompagnies) {
		this.typeCompagnies = typeCompagnies;
	}

	public Compagnie getCurrentCompagnie() {
		return currentCompagnie;
	}

	public void setCurrentCompagnie(Compagnie currentCompagnie) {
		this.currentCompagnie = currentCompagnie;
	}

	public Personne getCurrentAdmin() {
		return currentAdmin;
	}

	public void setCurrentAdmin(Personne currentAdmin) {
		this.currentAdmin = currentAdmin;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Compagnie> getSelection() {
		return selection;
	}

	public void setSelection(List<Compagnie> selection) {
		this.selection = selection;
	}

	public Compagnie getcurrentCompagnie() {
		return currentCompagnie;
	}

	public void setcurrentCompagnie(Compagnie currentCompagnie) {
		this.currentCompagnie = currentCompagnie;
	}

	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}
	
	public String getDeleteButtonText() {
		return selection.size() > 1 ? selection.size()+" choisis" : "supprimer";
	}
	
	public boolean hasSelection() {
		return this.selection != null && !this.selection.isEmpty();
	}



}
