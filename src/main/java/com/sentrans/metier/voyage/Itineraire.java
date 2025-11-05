package com.sentrans.metier.voyage;
// Generated 22 août 2025, 20:23:27 by Hibernate Tools 6.5.1.Final

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Itineraire implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	@JoinColumn(name = "villeArr")
	private Ville villeArr;
	
	@ManyToOne
	@JoinColumn(name = "villeDep")
	private Ville villeDep;
	
	@ManyToMany
	@JoinTable(
	    name = "itinerairevillepassage",
	    joinColumns = @JoinColumn(name = "iditineraire"),
	    inverseJoinColumns = @JoinColumn(name = "idville")
	)
	private Set<Ville> villePassages = new HashSet<>(0);
	
	private Integer distancetotal;
	private Integer dureetotal;
	
	@OneToMany(mappedBy = "itineraire")
	private Set<Voyage> voyages = new HashSet<>(0);

	public Itineraire() {
		this.villeArr = new Ville();
		this.villeDep = new Ville();
		this.villePassages = new HashSet<Ville>();
	}

	public Itineraire(int id, Ville villeArr, Ville villeDep, Set<Ville> villePassages) {
		this.id = id;
		this.villeArr = villeArr;
		this.villeDep = villeDep;
		this.villePassages = villePassages;
	}

	public Itineraire(int id, Ville villeArr, Ville villeDep,Set<Ville> villePassages,
		Integer distancetotal, Integer dureetotal, Set<Voyage> voyages) {
		this.id = id;
		this.villeArr = villeArr;
		this.villeDep = villeDep;
		this.villePassages = villePassages;
		this.distancetotal = distancetotal;
		this.dureetotal = dureetotal;
		this.voyages = voyages;
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	

	public Ville getVilleArr() {
		return villeArr;
	}

	public void setVilleArr(Ville villeArr) {
		this.villeArr = villeArr;
	}

	public Ville getVilleDep() {
		return villeDep;
	}

	public void setVilleDep(Ville villeDep) {
		this.villeDep = villeDep;
	}

	public Set<Ville> getVillePassages() {
		return villePassages;
	}

	public void setVillePassages(Set<Ville> villePassages) {
		this.villePassages = villePassages;
	}

	public Integer getDistancetotal() {
		return this.distancetotal;
	}

	public void setDistancetotal(Integer distancetotal) {
		this.distancetotal = distancetotal;
	}

	public Integer getDureetotal() {
		return this.dureetotal;
	}

	public void setDureetotal(Integer dureetotal) {
		this.dureetotal = dureetotal;
	}

	public Set<Voyage> getVoyages() {
		return this.voyages;
	}

	public void setVoyages(Set<Voyage> voyages) {
		this.voyages = voyages;
	}

	@Override
	public String toString() {
		return this.villeDep.getNom() + " - "+ this.villeArr.getNom() +"-"+ this.getDistancetotal()+" km(s)";
		
	}

}
