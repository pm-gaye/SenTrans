package com.sentrans.beans;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.dao.ReservationDAO;
import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.users.Voyageur;
import com.sentrans.metier.voyage.Accompagnant;
import com.sentrans.metier.voyage.Ticket;
import com.sentrans.metier.voyage.Ville;
import com.sentrans.metier.voyage.Voyage;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class DoReservationBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Inject
	private LoginBean loginBean;
	
	private Voyage currentVoyage;
	
	private List<Accompagnant> accompagnants;
	
//	private Compagnie selectedCompagnie;
	
	private List<Integer> selectedAccompagantsIds;

	private boolean forSomeoneElse;
	
	private String ownerTel;
	
	private String ownerName;
	
	private String prixTotal;
	
	//day details
	private LocalDate dateVoyage;
	private LocalDate today;
	
	@Inject 
	private ClientReservationBean clientReservationBean;
	
	private Set<Voyage> correspondingVoyages;

	private Ville villeDep;
	private Ville villeArr;
	private List<Ville> villes;
	private Voyage voyage;
	private List<Voyage> voyages;
	
	private Compagnie selectCompagnie;
	private String enteredText;

	
	public DoReservationBean() {
		this.dateVoyage = LocalDate.now();
		this.selectCompagnie = new Compagnie();
		this.voyages = new ArrayList<>();
		this.currentVoyage = new Voyage();
		this.selectedAccompagantsIds = new ArrayList<>();
		this.villeDep = new Ville();
		this.villeArr = new Ville();
		this.voyage = new Voyage();
	}
	@PostConstruct
	public void init() {
		today =  LocalDate.now();		    
		accompagnants = ReservationDAO.getVoyageurAccompagnants(loginBean.getConnectedPerson().getId());
		GenericDAO<Ville> villeDAO = new GenericDAOImpl<>(Ville.class);
		villes = villeDAO.findAll();
//		CompagnieDAO dao = new CompagnieDAO();
//		selectedCompagnie = dao.FetchCompagnieEagerMode(clientReservationBean.getCurrentCompagnie());
//		this.setCorrespondingVoyages(selectedCompagnie.getVoyages());
	}
	
	public Accompagnant getCorrespondingAcc(int idAcc) {
		for(Accompagnant a : accompagnants) {
			if(a.getId() == idAcc) {
				return a;
			}
		}
		return null;
	}
	public void validerReservation() {
		List<Ticket> ticketsToBuy = new ArrayList<>();
		Ticket ticket = new Ticket();
		ticket.setDate(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
		ticket.setVoyage(currentVoyage);
		ticket.setVoyageur((Voyageur)loginBean.getConnectedPerson());
		ticket.setOwnerName(loginBean.getConnectedPerson().getNom());
		ticket.setOwnerTel(loginBean.getConnectedPerson().getTelephone());
		ticketsToBuy.add(ticket);
		for(Integer i  : selectedAccompagantsIds) {
			Ticket ticketForAcc = new Ticket();
			ticketForAcc.setVoyage(currentVoyage);
			ticketForAcc.setVoyageur((Voyageur)loginBean.getConnectedPerson());
			ticketForAcc.setOwnerName(getCorrespondingAcc(i).getNomComplet());
			ticketForAcc.setOwnerTel(getCorrespondingAcc(i).getNumeroTel());
			ticketsToBuy.add(ticketForAcc);
		}
		System.out.println("i charge of validating the reservaion and all of the accompagant");
		for(Ticket t : ticketsToBuy) {
			System.out.println("Nom du Voyageur: "+ t.getVoyageur().getNom());
			System.out.println("Ville de depart: "+ t.getVoyage().getItineraire().getVilleDep().getNom());
			System.out.println("Ticket Owner Name: "+ t.getOwnerName());
			System.out.println("Ticket  Owner Tel: "+ t.getOwnerTel());

		}
		ReservationDAO.buyAllTicket(ticketsToBuy);
	}
    
	public String getEnteredText() {
		return enteredText;
	}

	public void setEnteredText(String enteredText) {
		this.enteredText = enteredText;
	}
	
	

	public Ville getVilleDep() {
		return villeDep;
	}

	public void setVilleDep(Ville villeDep) {
		this.villeDep = villeDep;
	}

	public Ville getVilleArr() {
		return villeArr;
	}

	public void setVilleArr(Ville villeArr) {
		this.villeArr = villeArr;
	}

	public List<Ville> getVilles() {
		return villes;
	}

	public void setVilles(List<Ville> villes) {
		this.villes = villes;
	}

	public Voyage getVoyage() {
		return voyage;
	}

	public void setVoyage(Voyage voyage) {
		this.voyage = voyage;
	}

	
	public LoginBean getLoginBean() {
		return loginBean;
	}
	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}
	
	public LocalDate getToday() { return today; }
	public LocalDate getDateVoyage() { return dateVoyage; }
	public void setDateVoyage(LocalDate dateVoyage) { this.dateVoyage = dateVoyage; }
	
	public String prepareReservation() {
		if(loginBean.getConnectedPerson() == null) {
			return "login.xhtml?faces-redirect=true";
		}
		return null;
	}
	
    public void printText() {
    	
    	List<Ticket> ticketsToBuy = new ArrayList<>();
		Ticket ticket = new Ticket();
		ticket.setVoyage(voyage);
		ticket.setVoyageur((Voyageur)loginBean.getConnectedPerson());
		ticket.setOwnerName(loginBean.getConnectedPerson().getNom());
		ticket.setOwnerTel(loginBean.getConnectedPerson().getTelephone());
		ticketsToBuy.add(ticket);
		for(Integer i  : selectedAccompagantsIds) {
			Ticket ticketForAcc = new Ticket();
			ticketForAcc.setVoyage(voyage);
			ticketForAcc.setVoyageur((Voyageur)loginBean.getConnectedPerson());
			ticketForAcc.setOwnerName(getCorrespondingAcc(i).getNomComplet());
			ticketForAcc.setOwnerTel(getCorrespondingAcc(i).getNumeroTel());
			ticketsToBuy.add(ticketForAcc);
		}
		System.out.println("i charge of validating the reservaion and all of the accompagant");
		for(Ticket t : ticketsToBuy) {
			System.out.println("Nom du Voyageur: "+ t.getVoyageur().getNom());
			System.out.println("Ville de depart: "+ t.getVoyage().getItineraire().getVilleDep().getNom());
			System.out.println("Ticket Owner Name: "+ t.getOwnerName());
			System.out.println("Ticket  Owner Tel: "+ t.getOwnerTel());

		}
		ReservationDAO.buyAllTicket(ticketsToBuy);
    	
		FacesMessage message = new FacesMessage(
    			FacesMessage.SEVERITY_INFO,
    			"sucess",
    			"Nouvelle reservation enregistree avec sucess!"
    			);
    	FacesContext.getCurrentInstance().addMessage(null, message);
    	
//    	Ticket ticket = new Ticket();
//    	ticket.setVoyageur((Voyageur)loginBean.getConnectedPerson());
//    	
//    	if( isforSomeoneElse()) {
//        	ticket.setOwnerName(ownerName);
//        	ticket.setOwnerTel(ownerTel);
//    	}else {
//    		ticket.setOwnerName(loginBean.getConnectedPerson().getPrenom() + " " + loginBean.getConnectedPerson().getNom());
//        	ticket.setOwnerTel(loginBean.getConnectedPerson().getTelephone());		
//    	}
//    	ticket.setVoyage(voyage);
//        ReservationDAO reservationDAO = new ReservationDAO();
//        reservationDAO.persit(ticket);
//    	FacesMessage message = new FacesMessage(
//    			FacesMessage.SEVERITY_INFO,
//    			"sucess",
//    			"Nouvelle reservation enregistree avec sucess!"
//    			);
//    	FacesContext.getCurrentInstance().addMessage(null, message);
    }
//	public Compagnie getSelectedCompagnie() {
//		return selectedCompagnie;
//	}
//	public void setSelectedCompagnie(Compagnie selectedCompagnie) {
//		this.selectedCompagnie = selectedCompagnie;
//	}
	public ClientReservationBean getClientReservationBean() {
		return clientReservationBean;
	}
	public void setClientReservationBean(ClientReservationBean clientReservationBean) {
		this.clientReservationBean = clientReservationBean;
	}
	public Set<Voyage> getCorrespondingVoyages() {
		return correspondingVoyages;
	}
	public void setCorrespondingVoyages(Set<Voyage> correspondingVoyages) {
		this.correspondingVoyages = correspondingVoyages;
	}
	
    public boolean isforSomeoneElse() {
		return forSomeoneElse;
	}
	public void setForSomeoneElse(boolean isItForSomeoneElse) {
		this.forSomeoneElse = isItForSomeoneElse;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	
	public String getOwnerTel() {
		return ownerTel;
	}
	public void setOwnerTel(String ownerTel) {
		this.ownerTel = ownerTel;
	}
	
	public List<Integer> getSelectedAccompagantsIds() {
		return selectedAccompagantsIds;
	}
	
	public void setSelectedAccompagantsIds(List<Integer> selectedAccompagantsIds) {
		this.selectedAccompagantsIds = selectedAccompagantsIds;
	}
	
	public void calculPrixTotal() {
		System.out.println("new request made!");
		if(selectedAccompagantsIds.size() == 0) {
			this.prixTotal = String.valueOf(this.currentVoyage.getPrix());
		}else {
			this.prixTotal = String.valueOf(this.currentVoyage.getPrix() + (this.currentVoyage.getPrix() * selectedAccompagantsIds.size()));
		}
		
	}
	
	public void calculPrixTotalv2() {
		GenericDAO<Voyage> dao = new GenericDAOImpl<>(Voyage.class);
		this.voyage = dao.findById(voyage.getId());
		System.out.println("new request made to calculPrixV2!");
		System.out.println("nombre selectionnee:"+this.selectedAccompagantsIds.size());
		if(selectedAccompagantsIds.size() == 0) {
			this.prixTotal = String.valueOf(this.voyage.getPrix());
		}else {
			this.prixTotal = String.valueOf(this.voyage.getPrix() + (this.voyage.getPrix() * selectedAccompagantsIds.size()));
		}
		
	}
	
	/**
	 * this method will return the compagnie that matched the condition
	 */
	public void findMatchedCompagnies() {
		System.out.println("i will give your the corresponding compagnies");
		
		voyages = (
				this.villeDep.getId() != 0 
				&& this.villeArr.getId() != 0 
				&& this.dateVoyage != LocalDate.now()
				) 
				? 
				ReservationDAO.getCorrespondingCompagnies(
						 this.villeDep,this.villeArr, this.dateVoyage
				)
				:
				Collections.emptyList();
		for(Voyage c : voyages) {
			System.out.println("compagnie: "+c.getCompagnie().getNom());
		}
	}
	
	public void findCorrespondingVoyages() {
		System.out.println("a request has just been made!");
//    		System.out.println("we are in...");
//    		this.correspondingVoyages = new HashSet<>();
//    	for(Voyage v : selectedCompagnie.getVoyages()) {
//    		System.out.println("we are looping");
//    		System.out.printf("current voyage: %s, the ville d'arrive: %s %n",v.getItineraire().getVilleArr().getId(),this.villeArr.getId());
//    		System.out.printf("current voyage %s, the ville de depart: %s %n",v.getItineraire().getVilleDep().getId(),this.villeDep.getId());
//    		if (v.getItineraire().getVilleArr().getId() == this.villeArr.getId() && v.getItineraire().getVilleDep().getId() == this.villeDep.getId()) {
//    			this.correspondingVoyages.add(v);
//    			System.out.printf("the voyage %s has passed the test %n",v);
//    		}
//    	}
    }
	public Voyage getCurrentVoyage() {
		return currentVoyage;
	}
	public void setCurrentVoyage(Voyage currentVoyage) {
		this.currentVoyage = currentVoyage;
	}
	
	
	public String getPrixTotal() {
		return this.voyage.getId() != 0  ? prixTotal +" Fcfa" : "";
	}
	public void setPrixTotal(String prixTotal) {
		this.prixTotal = prixTotal;
	}
	
	public void prepareValidation(Voyage v) {
		System.out.println("iam preparing the reservation");
		this.currentVoyage = v;
		this.prixTotal = String.valueOf(this.currentVoyage.getPrix());
	}
	public List<Accompagnant> getAccompagnants() {
		return accompagnants;
	}
	public void setAccompagnants(List<Accompagnant> accompagnants) {
		this.accompagnants = accompagnants;
	}
	public List<Voyage> getVoyages() {
		return voyages;
	}
	public void setVoyages(List<Voyage> voyages) {
		this.voyages = voyages;
	}
	public Compagnie getSelectCompagnie() {
		return selectCompagnie;
	}
	public void setSelectCompagnie(Compagnie selectCompagnie) {
		this.selectCompagnie = selectCompagnie;
	}
}
