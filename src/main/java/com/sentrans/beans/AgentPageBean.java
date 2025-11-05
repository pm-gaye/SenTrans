package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.AgentDAO;
import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.voyage.Status;
import com.sentrans.metier.voyage.Voyage;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class AgentPageBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private List<Voyage> agentListVoyage;
	private List<Voyage> listVoyageAcceptes;
	private List<Voyage> listVoyageEffectue;
	private List<Voyage> listVoyageEnCours;
	
	private Voyage currentVoyage;
	
	@Inject
	private LoginBean loginBean;
	
	public AgentPageBean() {
		this.currentVoyage = new Voyage();
		this.agentListVoyage = new ArrayList<>();
		this.listVoyageAcceptes = new ArrayList<>();
		this.listVoyageEffectue = new ArrayList<>();
	}
	
	@PostConstruct
	public void init() {
		AgentDAO dao = new AgentDAO();
		agentListVoyage = dao.getCurrentAgentListVoyage(loginBean.getConnectedPerson().getId());
		System.out.println("the size is:"+agentListVoyage.size());
		listVoyageAcceptes = AgentDAO.getAcceptedList(loginBean.getConnectedPerson().getId());
		listVoyageEffectue = AgentDAO.getHistorique(loginBean.getConnectedPerson().getId());
		listVoyageEnCours = AgentDAO.getEncoursList(loginBean.getConnectedPerson().getId());
	}

	public void valider(Voyage voyage) {
		if(AgentDAO.validateVoyage(voyage.getId(), loginBean.getConnectedPerson().getId())) {
			System.out.println("update a reussi");
		}
		System.out.println("this is just a test, validate button just got clicked!");
		
	}
	
	public String getAgentVoyageStatus(Voyage voyage) {
		return AgentDAO.agentFindStatus(voyage.getId(), loginBean.getConnectedPerson().getId());
	}
	
	public void marquerEncours(Voyage voyage) {
		voyage.setStatus(Status.ENCOURS);
		GenericDAO<Voyage> dao = new GenericDAOImpl<>(Voyage.class);	
		dao.update(voyage);
	}
	public void terminerVoyage(Voyage voyage) {
		voyage.setStatus(Status.TERMINEE);
		GenericDAO<Voyage> dao = new GenericDAOImpl<>(Voyage.class);	
		dao.update(voyage);
		System.out.println("le voyage est terminee");
	}
	public void rejerter() {
		System.out.println("this is just a test, reject button just got clicked!");
	}

	public List<Voyage> getAgentListVoyage() {
		return agentListVoyage;
	}

	public void setAgentListVoyage(List<Voyage> agentListVoyage) {
		this.agentListVoyage = agentListVoyage;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}
	
	public List<Voyage> getListVoyageAcceptes() {
		return listVoyageAcceptes;
	}

	public void setListVoyageAcceptes(List<Voyage> listVoyageAcceptes) {
		this.listVoyageAcceptes = listVoyageAcceptes;
	}

	public List<Voyage> getListVoyageEffectue() {
		return listVoyageEffectue;
	}

	public void setListVoyageEffectue(List<Voyage> listVoyageEffectue) {
		this.listVoyageEffectue = listVoyageEffectue;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public Voyage getCurrentVoyage() {
		return currentVoyage;
	}

	public void setCurrentVoyage(Voyage currentVoyage) {
		this.currentVoyage = currentVoyage;
	}
	
	public void details(Voyage v) {
		this.currentVoyage = v;
		System.out.println("ism charged of printing the details!");
	}

	public List<Voyage> getListVoyageEnCours() {
		return listVoyageEnCours;
	}

	public void setListVoyageEnCours(List<Voyage> listVoyageEnCours) {
		this.listVoyageEnCours = listVoyageEnCours;
	}
	

}
