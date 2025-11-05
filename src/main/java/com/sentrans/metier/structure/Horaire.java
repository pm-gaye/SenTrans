package com.sentrans.metier.structure;

import java.sql.Time;
import java.time.LocalTime;

import com.sentrans.metier.voyage.Ville;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
public class Horaire implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	@JoinColumn(name = "idvillearr")
	private Ville villeArr;
	@ManyToOne
	@JoinColumn(name = "idvilldep")
	private Ville villeDep;
	@ManyToOne
	@JoinColumn(name = "idcomp")
	private Compagnie compagnie;
	private String jour;
	
	@Temporal(value = TemporalType.TIME)
	private LocalTime heurdep;
	private Integer prix;

	public Horaire() {
	}

	public Horaire(int id, Ville villeArr) {
		this.id = id;
		this.villeArr = villeArr;
	}

	public Horaire(int id, Ville villeArr, Ville villeDep, Compagnie compagnie, String jour, LocalTime heurdep,
		Integer prix) {
		this.id = id;
		this.villeArr = villeArr;
		this.villeDep = villeDep;
		this.compagnie = compagnie;
		this.jour = jour;
		this.heurdep = heurdep;
		this.prix = prix;
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Ville getVilleArr() {
		return this.villeArr;
	}

	public void setVilleArr(Ville villeArr) {
		this.villeArr = villeArr;
	}

	public Ville getVilleDep() {
		return this.villeDep;
	}

	public void setVilleDep(Ville villeDep) {
		this.villeDep = villeDep;
	}

	public Compagnie getCompagnie() {
		return this.compagnie;
	}

	public void setCompagnie(Compagnie compagnie) {
		this.compagnie = compagnie;
	}

	public String getJour() {
		return this.jour;
	}

	public void setJour(String jour) {
		this.jour = jour;
	}

	public LocalTime getHeurdep() {
		return this.heurdep;
	}

	public void setHeurdep(LocalTime heurdep) {
		this.heurdep = heurdep;
	}

	public Integer getPrix() {
		return this.prix;
	}

	public void setPrix(Integer prix) {
		this.prix = prix;
	}
    public String toString() {
    	return this.villeDep.getNom()+ " - "+this.villeArr.getNom();
    }
}
