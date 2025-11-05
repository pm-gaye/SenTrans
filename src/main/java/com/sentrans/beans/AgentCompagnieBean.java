package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.AgentDAO;
import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.users.Poste;
import com.sentrans.metier.users.Profil;
import com.sentrans.metier.users.Role;
import com.sentrans.utils.SecurityUtil;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class AgentCompagnieBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<AgentCompagnie> listDesAgentCompagnies;
	
	private List<AgentCompagnie> selection;
	
	private List<Poste> postes;
	private List<Role> roles;
	private List<Profil> profiles;
	
	private AgentCompagnie currentAgentCompagnie = new AgentCompagnie();
	private boolean editMode;
	
	GenericDAO<AgentCompagnie> dao = null;
	
	AgentCompagnie  currentAdmin = null;

	public AgentCompagnieBean() {
		this.selection = new ArrayList<>();
	}
	@PostConstruct
	public void init() {
		GenericDAO<Poste> postDAO = new GenericDAOImpl<>(Poste.class);
		GenericDAO<Role> roleDAO = new GenericDAOImpl<>(Role.class);
		GenericDAO<Profil> profilDAO = new GenericDAOImpl<>(Profil.class);
		
		postes = postDAO.findAll();
		roles = roleDAO.findAll();
		profiles = profilDAO.findAll();
		
		for(Poste p  : postes) {
			System.out.println("poste:"+p.getLibelle());
		}
		dao = new GenericDAOImpl<>(AgentCompagnie.class);
		currentAgentCompagnie.setPoste(new Poste());
		currentAgentCompagnie.setProfil(new Profil());
		currentAgentCompagnie.setRole(new Role());

		if (loginBean.getConnectedPerson() != null) {
			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
		}
		listDesAgentCompagnies = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
	}
	
	public void edit(AgentCompagnie agent) {
		System.out.println("edit button clicked!");
	}
	
	public void detail(AgentCompagnie agent) {
		System.out.println("edit button clicked!");
	}
	public void delete(AgentCompagnie agent) {
		GenericDAO<AgentCompagnie> daoAgent = new GenericDAOImpl<>(AgentCompagnie.class);
		daoAgent.remove(agent);
		listDesAgentCompagnies = daoAgent.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(AgentCompagnie v) {
		currentAgentCompagnie = v; 
		currentAgentCompagnie.setMotdepass("");
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {		
		System.out.print("the addition is being preparation...");
		currentAgentCompagnie = new AgentCompagnie();
		currentAgentCompagnie.setPoste(new Poste());
		currentAgentCompagnie.setProfil(new Profil());
		currentAgentCompagnie.setRole(new Role());
        editMode = false;
	}
	
	public void ajouter() {
		
		AgentDAO daoAgent = new AgentDAO();
		GenericDAO<AgentCompagnie> dao = new GenericDAOImpl<>(AgentCompagnie.class);
		currentAgentCompagnie.setMotdepass(SecurityUtil.HashPassword(currentAgentCompagnie.getMotdepass()));
		currentAgentCompagnie.setCompagnie(currentAdmin.getCompagnie());
		
		if(editMode) {
			daoAgent.update(currentAgentCompagnie);
			System.out.println("agent mis a jour avec success");
		}else {
			daoAgent.persist(currentAgentCompagnie);
			listDesAgentCompagnies = dao.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());

		}
        System.out.println("there we go again...");
		
	}
	
	public void supprimerSelection() {
		System.out.println("iam about to delete everything!");
	}

	public List<AgentCompagnie> getListDesAgentCompagnies() {
		return listDesAgentCompagnies;
	}

	public void setListDesAgentCompagnies(List<AgentCompagnie> listDesAgentCompagnies) {
		this.listDesAgentCompagnies = listDesAgentCompagnies;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<AgentCompagnie> getSelection() {
		return selection;
	}

	public void setSelection(List<AgentCompagnie> selection) {
		this.selection = selection;
	}

	public AgentCompagnie getCurrentAgentCompagnie() {
		return currentAgentCompagnie;
	}

	public void setCurrentAgentCompagnie(AgentCompagnie currentAgentCompagnie) {
		this.currentAgentCompagnie = currentAgentCompagnie;
	}

	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}

	public List<Poste> getPostes() {
		return postes;
	}

	public void setPostes(List<Poste> postes) {
		this.postes = postes;
	}

	public List<Role> getRoles() {
		return roles;
	}

	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}

	public List<Profil> getProfiles() {
		return profiles;
	}

	public void setProfiles(List<Profil> profiles) {
		this.profiles = profiles;
	}
	
	public boolean hasSelection() {
		return this.selection != null && !this.selection.isEmpty();
	}
	
	public String getDeleteButtonText() {
		return selection.size() > 1 ? selection.size()+" choisis" : "supprimer";
	}
	 
	
		public static String wordTruncate (String word, int start, int end) {
			 if(word.length()<=4 )
				 return word;
			 return word.substring(start, end) + "...";
		}
	

	


}
