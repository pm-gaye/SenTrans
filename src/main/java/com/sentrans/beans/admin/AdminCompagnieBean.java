package com.sentrans.beans.admin;

import java.io.Serializable;
import java.util.List;

import com.sentrans.metier.structure.Compagnie;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named
@ViewScoped
public class AdminCompagnieBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	
	List<Compagnie> listDesCompagnie;
	Compagnie currentCompagnie;
	private boolean editMode;
	

	public AdminCompagnieBean() {
		currentCompagnie = new Compagnie();
	}
	public List<Compagnie> getListDesCompagnie() {
		return listDesCompagnie;
	}
	public void setListDesCompagnie(List<Compagnie> listDesCompagnie) {
		this.listDesCompagnie = listDesCompagnie;
	}
	
	
	
	public Compagnie getCurrentCompagnie() {
		return currentCompagnie;
	}
	public void setCurrentCompagnie(Compagnie currentCompagnie) {
		this.currentCompagnie = currentCompagnie;
	}
	public boolean isEditMode() {
		return editMode;
	}
	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}
	
	public void prepareEdit(Compagnie c) {
		System.out.println("let's prepare the edit");
		this.editMode = true;
		this.currentCompagnie = c;
	}
	
	public void prepareAjout(Compagnie c) {
		System.out.println("let's prepare the addition");
		this.editMode = false;
		this.currentCompagnie = c;
	}
	
	public void persitCompagnie(Compagnie c) {
		System.out.println("The compagnie will be peristed here!");
	}
	
	
	

}
