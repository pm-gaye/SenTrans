package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Service;
import com.sentrans.metier.users.AgentCompagnie;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class ServiceBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<Service> listDesServices;
	
	private List<Service> selection;
	
	private Service currentService;
	private boolean editMode;
	private AgentCompagnie currentAdmin;
	private GenericDAO<Service> dao ;
	
	public ServiceBean() {
		currentService = new Service();
		selection = new ArrayList<>();
	}
	
	@PostConstruct
	public void init() {
		
        dao = new GenericDAOImpl<>(Service.class);
		
		if (loginBean.getConnectedPerson() != null) {
			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
		}
		listDesServices = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
		
//		GenericDAO<Service> dao = new GenericDAOImpl<>(Service.class);
//		listDesServices = dao.findAll();
		
//		AgentCompagnie currentAdmin = null;
//		if (loginBean.getConnectedPerson() != null) {
//			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
//		}
//		listDesServices = dao.getServicesByCompagnie(currentAdmin.getCompagnie().getId());
	}
	
	public void edit(Service service) {
		System.out.println("edit button clicked!");
	}
	
	public void detail(Service service) {
		System.out.println("edit button clicked!");
		
	}
	public void delete(Service service) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Service v) {
		currentService = v; 
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentService = new Service();
        editMode = false;
	}
	
	public void ajouter() {
      if(editMode) {
    	  dao.update(currentService);
    	  System.out.println("service mis a jour avec success");
      }
      else {
    	  currentService.setCompagnie(currentAdmin.getCompagnie());
    	  dao.persist(currentService);
    	  listDesServices = dao.findAll();
    	  System.out.println("nouveau service ajoutee");
      }
      
		
	}
	
	public void supprimerSelection() {
		
	}

	public List<Service> getListDesServices() {
		return listDesServices;
	}

	public void setListDesServices(List<Service> listDesServices) {
		this.listDesServices = listDesServices;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Service> getSelection() {
		return selection;
	}

	public void setSelection(List<Service> selection) {
		this.selection = selection;
	}

	public Service getcurrentService() {
		return currentService;
	}

	public void setcurrentService(Service currentService) {
		this.currentService = currentService;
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
