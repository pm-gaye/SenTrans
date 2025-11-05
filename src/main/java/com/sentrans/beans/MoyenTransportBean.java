package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.transport.Caracteristiques;
import com.sentrans.metier.transport.MoyenTransport;
import com.sentrans.metier.users.AgentCompagnie;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class MoyenTransportBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	AgentCompagnie currentAdmin = null;

	private List<MoyenTransport> listDesMoyenTransports;
//	private List<Caracteristiques> listDesCaracteristiques;

	private List<MoyenTransport> selection;

	private String deleteButtonText;
	private MoyenTransport currentMoyenTransport = new MoyenTransport();
//	private List<Caracteristiques> currentCaracteristiques;
	private boolean editMode;

	@PostConstruct
	public void init() {

		GenericDAO<MoyenTransport> dao = new GenericDAOImpl<>(MoyenTransport.class);

		
		if (loginBean.getConnectedPerson() != null) {
			currentAdmin = (AgentCompagnie) loginBean.getConnectedPerson();
		}
		listDesMoyenTransports = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
//		listDesCaracteristiques = new ArrayList<>();
        
		this.selection = new ArrayList<MoyenTransport>();

	}

	public void edit(MoyenTransport moyenTransport) {
		System.out.println("edit button clicked!");
	}

	public void detail(MoyenTransport moyenTransport) {
		System.out.println("details button clicked!");
		currentMoyenTransport = moyenTransport;
	}

	public void delete(MoyenTransport moyenTransport) {
		System.out.println("edit button clicked!");
	}

	public void prepareEdit(MoyenTransport v) {
		currentMoyenTransport = v;
//		setCurrentCaracteristiques(new ArrayList<>(v.getCaracteristiqueses()));
		editMode = true;
		System.out.println("the edit is being prepared!");
	}

	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentMoyenTransport = new MoyenTransport();
		editMode = false;
	}

	public void ajouter() {
       GenericDAO<MoyenTransport> dao = new GenericDAOImpl<>(MoyenTransport.class);
       if (editMode) {
    	   dao.update(currentMoyenTransport);
    	   System.out.println("entitee just got updated!");
       }else {
           dao.persist(currentMoyenTransport);
    	   System.out.println("entitee just got persisted!");
       }
	}

	public void supprimerSelection() {
		for(MoyenTransport m : selection) {
			System.out.println(m.getLibelle());
		}
        System.out.println("supprimer selection clicked!");
	}

	public List<MoyenTransport> getListDesMoyenTransports() {
		return listDesMoyenTransports;
	}

	public void setListDesMoyenTransports(List<MoyenTransport> listDesMoyenTransports) {
		this.listDesMoyenTransports = listDesMoyenTransports;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	
	public AgentCompagnie getCurrentAdmin() {
		return currentAdmin;
	}

	public void setCurrentAdmin(AgentCompagnie currentAdmin) {
		this.currentAdmin = currentAdmin;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<MoyenTransport> getSelection() {
		return selection;
	}

	
//	public List<Caracteristiques> getListDesCaracteiristiques() {
//		return listDesCaracteristiques;
//	}
//
//	public void setListDesCaracteiristiques(List<Caracteristiques> listDesCaracteiristiques) {
//		this.listDesCaracteristiques = listDesCaracteiristiques;
//	}

	public void setSelection(List<MoyenTransport> selection) {
		this.selection = selection;
	}

	public MoyenTransport getcurrentMoyenTransport() {
		return currentMoyenTransport;
	}

	public void setcurrentMoyenTransport(MoyenTransport currentMoyenTransport) {
		this.currentMoyenTransport = currentMoyenTransport;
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

			return this.selection.size() > 1 ? this.selection.size() + " selectionnes" : "supprimer";

	}



	public MoyenTransport getCurrentMoyenTransport() {
		return currentMoyenTransport;
	}

	public void setCurrentMoyenTransport(MoyenTransport currentMoyenTransport) {
		this.currentMoyenTransport = currentMoyenTransport;
	}

//	public List<Caracteristiques> getListDesCaracteristiques() {
//		return listDesCaracteristiques;
//	}
//
//	public void setListDesCaracteristiques(List<Caracteristiques> listDesCaracteristiques) {
//		this.listDesCaracteristiques = listDesCaracteristiques;
//	}
//
//	public List<Caracteristiques> getCurrentCaracteristiques() {
//		return currentCaracteristiques;
//	}
//
//	public void setCurrentCaracteristiques(List<Caracteristiques> currentCaracteristiques) {
//		this.currentCaracteristiques = currentCaracteristiques;
//	}

	

}
