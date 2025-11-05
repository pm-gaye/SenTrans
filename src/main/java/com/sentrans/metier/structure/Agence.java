package com.sentrans.metier.structure;
// Generated 22 août 2025, 20:23:27 by Hibernate Tools 6.5.1.Final

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;



@Entity
public class Agence extends Structure implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@ManyToOne
	@JoinColumn(name = "comid")
	private Compagnie compagnie;
	
	@ManyToOne
	@JoinColumn(name = "typeid")
	private TypeAgence typeAgence;
	
	@OneToMany(mappedBy = "agence",fetch = FetchType.LAZY)
	private Set<VarieteTypeAgence> varieteTypeAgences = new HashSet<>(0);
	
	private Integer nbreemployee;
	
//	private String adresse;
	


	public Agence() {
	}


	public Agence( Compagnie compagnie, TypeAgence typeAgence, Integer nbreemployee) {
		this.compagnie = compagnie;
		this.typeAgence = typeAgence;
		this.nbreemployee = nbreemployee;
	}



	public Compagnie getCompagnie() {
		return this.compagnie;
	}

	public void setCompagnie(Compagnie compagnie) {
		this.compagnie = compagnie;
	}

	public TypeAgence getTypeagence() {
		return this.typeAgence;
	}

	public void setTypeagence(TypeAgence typeAgence) {
		this.typeAgence = typeAgence;
	}

	public Integer getNbreemployee() {
		return this.nbreemployee;
	}

	public void setNbreemployee(Integer nbreemployee) {
		this.nbreemployee = nbreemployee;
	}


	public TypeAgence getTypeAgence() {
		return typeAgence;
	}


	public void setTypeAgence(TypeAgence typeAgence) {
		this.typeAgence = typeAgence;
	}


	public Set<VarieteTypeAgence> getVarieteTypeAgences() {
		return varieteTypeAgences;
	}


	public void setVarieteTypeAgences(Set<VarieteTypeAgence> varieteTypeAgences) {
		this.varieteTypeAgences = varieteTypeAgences;
	}



	

//
//	public String getAdresse() {
//		return adresse;
//	}
//
//
//	public void setAdresse(String adresse) {
//		this.adresse = adresse;
//	}



	
	

}
