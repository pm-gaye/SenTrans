package com.sentrans.beans;

import java.io.Serializable;

import com.sentrans.metier.users.Personne;
import com.sentrans.metier.users.Voyageur;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class ProfilBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Voyageur voyageur;
	
	
	private Personne currentPerson;
	
	public ProfilBean() {
		
	}
	
	@PostConstruct
	public void init() {
		System.out.println("this is just a test!");
	}

	public Voyageur getVoyageur() {
		return voyageur;
	}

	public void setVoyageur(Voyageur voyageur) {
		this.voyageur = voyageur;
	}
	
	public void viewInformations() {
		System.out.println("Here is all your information!");
	}
	
	public void editProfil() {
		System.out.println("we will edit the profil here.");

	}
	
	public void goHome() {
		System.out.println("let's go home.");
	}
	public void applyModification() {
		System.out.println("here is where we will do the thing!");
	}



	public Personne getCurrentPerson() {
		return currentPerson;
	}

	public void setCurrentPerson(Personne currentPerson) {
		this.currentPerson = currentPerson;
	}
	
	public String toAccompagnantPage() {
		return "accompagnant/addAcomp.xhtml?faces-redirect=true";
	}
	

}
