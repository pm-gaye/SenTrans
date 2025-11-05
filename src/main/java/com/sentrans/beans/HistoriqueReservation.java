package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.voyage.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class HistoriqueReservation implements Serializable{
	
	@Inject
	LoginBean loginBean = new LoginBean();

	private static final long serialVersionUID = 1L;
	
	private List<Ticket> clientReservations;

	
	public HistoriqueReservation() {
		this.clientReservations =  new ArrayList<>();
	}
	
	@PostConstruct 
	public void init(){
		GenericDAO<Ticket> dao = new GenericDAOImpl<>(Ticket.class);
		clientReservations = dao.getListOfTicketByVoyeurId(loginBean.getConnectedPerson().getId());
	}

	public List<Ticket> getClientReservations() {
		return clientReservations;
	}

	public void setClientReservations(List<Ticket> clientReservations) {
		this.clientReservations = clientReservations;
	}
	
	

}
