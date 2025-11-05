package com.sentrans.metier.users;
// Generated 22 août 2025, 20:23:27 by Hibernate Tools 6.5.1.Final

import java.util.HashSet;
import java.util.Set;

import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.voyage.Voyage;
import com.sentrans.utils.MailSender;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostPersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "agentcompagnie")

public class AgentCompagnie extends Personne implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	
	@ManyToOne
	@JoinColumn(name="postid")
	private Poste poste;
	@ManyToOne
	@JoinColumn(name = "compid")
	private Compagnie compagnie;
	private String codesecret;
	@ManyToMany(mappedBy = "agentCompagnies", fetch = FetchType.LAZY)
	private Set<Voyage> voyages = new HashSet<>(0);
	
	private String matricule;

	public AgentCompagnie() {
		this.poste = new Poste();
		this.role = new Role();
		this.profil = new Profil();
	}
	
	public void sendConfirmMessage() { 
		MailSender.send(this.getLogin(), 
				"COnfirmation d'inscription",
				"Bonjour, bien venu dans Sentrans, votre matricule est:"+this.matricule
		);
	}
	public AgentCompagnie(Poste poste, Compagnie compagnie, String codesecret, Set<Voyage> voyages) {
		this.poste = poste;
		this.compagnie = compagnie;
		this.codesecret = codesecret;
		this.voyages = voyages;
	}
	public Poste getPoste() {
		return this.poste;
	}

	public void setPoste(Poste poste) {
		this.poste = poste;
	}

	public Compagnie getCompagnie() {
		return this.compagnie;
	}

	public void setCompagnie(Compagnie compagnie) {
		this.compagnie = compagnie;
	}


	public String getCodesecret() {
		return this.codesecret;
	}

	public void setCodesecret(String codesecret) {
		this.codesecret = codesecret;
	}

	public Set<Voyage> getVoyages() {
		return this.voyages;
	}

	public void setVoyages(Set<Voyage> voyages) {
		this.voyages = voyages;
	}
	
	
	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String toString() {
		return this.getMatricule()+" - "+this.getNom()+" - "+this.getPrenom();
	}
}
