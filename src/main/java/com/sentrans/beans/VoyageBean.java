package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.sentrans.dao.AgentDAO;
import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.dao.VoyageDAO;
import com.sentrans.metier.transport.MoyenTransport;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.voyage.Itineraire;
import com.sentrans.metier.voyage.Status;
import com.sentrans.metier.voyage.TypeVoyage;
import com.sentrans.metier.voyage.Voyage;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@ViewScoped
@Named
public class VoyageBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<Voyage> listDesVoyages;
	private List<Integer> listeDesAgentsIds;
	private List<AgentCompagnie>  listDesAgents;
	private List<Integer> listeDesMoyensIds;
	
	private List<AgentCompagnie> listDesChauffeurs;
	private List<AgentCompagnie> listDesControlleurs;
	private List<AgentCompagnie> listDesApprentis;
	
	private List<Integer> listDesChauffeursIds;
	private List<Integer> listDesControlleursIds;
	private List<Integer> listDesApprentisIds;

	private List<MoyenTransport>  listDesMoyens;
	private List<Voyage> selection;
	AgentCompagnie currentAdmin = null;

	private Voyage currentVoyage = new Voyage();
	private boolean editMode;
	
	private List<Itineraire> listDesItineraires;
	
	
	
	public VoyageBean() {
//		currentVoyage.setItineraire(new Itineraire());
//		currentVoyage.getItineraire().setVilleDep(new Ville());
//		currentVoyage.getItineraire().setVilleArr(new Ville());
		selection = new ArrayList<>();
		
		listDesItineraires = new ArrayList<>();	
		listeDesAgentsIds = new ArrayList<>();
		listeDesMoyensIds = new ArrayList<>();
		
		listDesAgents = new ArrayList<>();
		
		this.listDesApprentisIds = new ArrayList<>();
		this.listDesChauffeursIds = new ArrayList<>();
		this.listDesControlleursIds = new ArrayList<>();
		
		listDesApprentis = new ArrayList<>();
		listDesControlleurs = new ArrayList<>();
		listDesChauffeurs = new ArrayList<>();
	}
	
	@PostConstruct
	public void init() {
		VoyageDAO dao = new VoyageDAO();
		GenericDAO<Itineraire> itineraireDAO = new GenericDAOImpl<>(Itineraire.class);
//		GenericDAO<AgentCompagnie> agentCompagnieDAO = new GenericDAOImpl<>(AgentCompagnie.class);
		GenericDAO<MoyenTransport> moyenTransportDAO = new GenericDAOImpl<>(MoyenTransport.class);

		
		
		if (loginBean.getConnectedPerson() != null) {
			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
		}
		
//		listDesAgents = AgentDAO.getListOfAgentByCompagnieId(currentAdmin.getCompagnie().getId());
		listDesChauffeurs = AgentDAO.getListOfChauffeurByCompagnieId(currentAdmin.getCompagnie().getId());
	    listDesControlleurs = AgentDAO.getListOfControlleursByCompagnieId(currentAdmin.getCompagnie().getId());
	    listDesApprentis = AgentDAO.getListOfApprentiByCompagnieId(currentAdmin.getCompagnie().getId());

	    System.out.println("Chauffeurs size: " + listDesChauffeurs.size());
	    System.out.println("Controlleurs size: " + listDesControlleurs.size());
	    System.out.println("Apprentis size: " + listDesApprentis.size());
		
		System.out.println("SIZE: "+listDesApprentis.size()+ " : "+listDesChauffeurs.size()+ " : "+listDesControlleurs.size());
	    listDesMoyens = moyenTransportDAO.getListOfByCompagnieId(currentAdmin.getCompagnie().getId());
	    
	    listDesItineraires = itineraireDAO.findAll();
				
		listDesVoyages = dao.getVoyagesByCompagnie(currentAdmin.getCompagnie().getId());
		currentVoyage.setItineraire(new Itineraire());
	}
	
	public void edit(Voyage voyage) {
		System.out.println("edit button clicked!");
	}
	
	public void detail(Voyage voyage) {
		currentVoyage = voyage;
		System.out.println("THIS IS THE VILLE_DEP:"+currentVoyage.getItineraire().toString());
		System.out.println("detail button clicked!");
	}
	public void delete(Voyage voyage) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Voyage v) {
		currentVoyage = v; 
		
		for(AgentCompagnie agt :  v.getAgentcompagnies()) listeDesAgentsIds.add(agt.getId());
		for(MoyenTransport voy : v.getMoyentransports()) listeDesMoyensIds.add(voy.getId());
		
        editMode = true;
        System.out.println("the edit is being prepared!");
	}
	
	public void prepareAjout() {
		System.out.print("the addition is being preparation...");
		currentVoyage = new Voyage();
		listeDesAgentsIds = new ArrayList<>();
		listeDesMoyensIds = new ArrayList<>();
		this.listDesApprentisIds = new ArrayList<>();
		this.listDesChauffeursIds = new ArrayList<>();
		this.listDesControlleursIds = new ArrayList<>();
		currentVoyage.setItineraire(new Itineraire());
        editMode = false;
	}
	
	public void ajouter() {
		
  	  GenericDAO<AgentCompagnie> agentDAO = new GenericDAOImpl<>(AgentCompagnie.class);
  	  GenericDAO<MoyenTransport> moyenDAO = new GenericDAOImpl<>(MoyenTransport.class);
  	  GenericDAO<Voyage> voyageDAO = new GenericDAOImpl<>(Voyage.class);
  	  GenericDAO<TypeVoyage> typeCompDAO = new GenericDAOImpl<>(TypeVoyage.class);
  	  
  	  List<AgentCompagnie> allAgent = new ArrayList<>();
  	  allAgent.addAll(agentDAO.getListOfByIds(this.listDesApprentisIds));
  	  allAgent.addAll(agentDAO.getListOfByIds(this.listDesChauffeursIds));
  	  allAgent.addAll(agentDAO.getListOfByIds(this.listDesControlleursIds));

	  currentVoyage.setAgentcompagnies(new HashSet<>(allAgent));
	  currentVoyage.setMoyentransports(new HashSet<>(moyenDAO.getListOfByIds(listeDesMoyensIds)));
      if(editMode) {
    	  System.out.println("we are editing the voyage.");
    	  voyageDAO.update(currentVoyage);
      }
      else {
    	  System.out.println("--- the user entered voyage info ---");
    	  System.out.println("heur de depart:"+this.currentVoyage.getHeurDepart());
    	  System.out.println("heur de d'arrivee:"+this.currentVoyage.getHeurArrivee());
    	  System.out.println("date de depart:"+this.currentVoyage.getDateDepart());
    	  System.out.println("date d'arrivee:"+this.currentVoyage.getDateArrivee());
    	  System.out.println("Poid max bagage:"+this.currentVoyage.getPoidmaxbagage());
    	  System.out.println("Status:"+this.currentVoyage.getStatus());
    	  System.out.println("est Plaine:"+this.currentVoyage.getEstPlaine());

    	  System.out.println("--- Les Moyens de transport de cette voyage ---");
    	  
    	  for(int m : listeDesMoyensIds) {
    		  System.out.println("agent id:"+m);
    	  }
    	  
          System.out.println("--- Les agents  de cette voyage ---");
    	  
    	  for(int i : listeDesAgentsIds) {
    		  System.out.println("agent id:"+i);
    	  }
    	  
    	  currentVoyage.setCompagnie(currentAdmin.getCompagnie());
    	  currentVoyage.setTypevoyage(typeCompDAO.findByLibelle("terrestre"));
    	  voyageDAO.persist(currentVoyage);

      }
		
	}
	
	public void supprimerSelection() {
		
	}

	public List<Voyage> getListDesVoyages() {
		return listDesVoyages;
	}

	public void setListDesVoyages(List<Voyage> listDesVoyages) {
		this.listDesVoyages = listDesVoyages;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Voyage> getSelection() {
		return selection;
	}



	public void setSelection(List<Voyage> selection) {
		this.selection = selection;
	}

	public Voyage getCurrentVoyage() {
		return currentVoyage;
	}

	public void setCurrentVoyage(Voyage currentVoyage) {
		this.currentVoyage = currentVoyage;
	}

	
	public List<Itineraire> getListDesItineraires() {
		return listDesItineraires;
	}

	public void setListDesItineraires(List<Itineraire> listDesItineraires) {
		this.listDesItineraires = listDesItineraires;
	}

	
	public List<Integer> getListeDesAgentsIds() {
		return listeDesAgentsIds;
	}

	public void setListeDesAgentsIds(List<Integer> listeDesAgentsIds) {
		this.listeDesAgentsIds = listeDesAgentsIds;
	}

	public List<AgentCompagnie> getListeDesAgents() {
		return listDesAgents;
	}

	public void setListeDesAgents(List<AgentCompagnie> listeDesAgents) {
		this.listDesAgents = listeDesAgents;
	}

	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}
	
	public boolean hasSelection() {
		return selection != null && !selection.isEmpty();
	}
	
	public String getDeleteButtonText() {
		int len = selection.size();
		return len > 1 ? len+" selectionnees" : "suppimer";
	}

	public List<Integer> getListeDesMoyensIds() {
		return listeDesMoyensIds;
	}

	public void setListeDesMoyensIds(List<Integer> listeDesMoyensIds) {
		this.listeDesMoyensIds = listeDesMoyensIds;
	}

	public List<MoyenTransport> getListDesMoyens() {
		return listDesMoyens;
	}

	public void setListDesMoyens(List<MoyenTransport> listDesMoyens) {
		this.listDesMoyens = listDesMoyens;
	}

	public List<AgentCompagnie> getListDesAgents() {
		return listDesAgents;
	}

	public void setListDesAgents(List<AgentCompagnie> listDesAgents) {
		this.listDesAgents = listDesAgents;
	}
	
	public Status[] getAllStatus() {
		return Status.values();
	}

	public List<AgentCompagnie> getListDesChauffeurs() {
		return listDesChauffeurs;
	}

	public void setListDesChauffeurs(List<AgentCompagnie> listDesChauffeurs) {
		this.listDesChauffeurs = listDesChauffeurs;
	}

	public List<AgentCompagnie> getListDesControlleurs() {
		return listDesControlleurs;
	}

	public void setListDesControlleurs(List<AgentCompagnie> listDesControlleurs) {
		this.listDesControlleurs = listDesControlleurs;
	}

	public List<AgentCompagnie> getListDesApprentis() {
		return listDesApprentis;
	}

	public void setListDesApprentis(List<AgentCompagnie> listDesApprentis) {
		this.listDesApprentis = listDesApprentis;
	}

	public AgentCompagnie getCurrentAdmin() {
		return currentAdmin;
	}

	public void setCurrentAdmin(AgentCompagnie currentAdmin) {
		this.currentAdmin = currentAdmin;
	}
	
	
	
	public List<Integer> getListDesChauffeursIds() {
		return listDesChauffeursIds;
	}

	public void setListDesChauffeursIds(List<Integer> listDesChauffeursIds) {
		this.listDesChauffeursIds = listDesChauffeursIds;
	}

	public List<Integer> getListDesControlleursIds() {
		return listDesControlleursIds;
	}

	public void setListDesControlleursIds(List<Integer> listDesControlleursIds) {
		this.listDesControlleursIds = listDesControlleursIds;
	}

	public List<Integer> getListDesApprentisIds() {
		return listDesApprentisIds;
	}

	public void setListDesApprentisIds(List<Integer> listDesApprentisIds) {
		this.listDesApprentisIds = listDesApprentisIds;
	}

//	public void handleProfilAgent() {
//		for(AgentCompagnie a : listDesAgents) {
//			if(a.getPoste().getLibelle().equals("controlleur"))
//				listDesControlleurs.add(a);
//			
//			if(a.getPoste().getLibelle().equals("chauffeur"))
//				listDesChauffeurs.add(a);
//			
//			if(a.getPoste().getLibelle().equals("apprenti"))
//				listDesApprentis.add(a);
//		}
	//}
	
}
