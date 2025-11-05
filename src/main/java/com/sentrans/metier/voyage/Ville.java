package com.sentrans.metier.voyage;
// Generated 22 août 2025, 20:23:27 by Hibernate Tools 6.5.1.Final



import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Ville implements java.io.Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	@JoinColumn(name = "idpays")
	private Pays pays;
	private String nom;
	
	@ManyToMany(mappedBy = "villePassages", fetch = FetchType.LAZY)
	private Set<Itineraire> itineraires = new HashSet<>(0);

	public Ville() {
		this.pays = new Pays();
	}

	public Ville(int id, Pays pays) {
		this.id = id;
		this.pays = pays;
	}

	public Ville(int id, Pays pays, String nom) {
		this.id = id;
		this.pays = pays;
		this.nom = nom;
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Pays getPays() {
		return this.pays;
	}

	public void setPays(Pays pays) {
		this.pays = pays;
	}

	public String getNom() {
		return this.nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	@Override
	public boolean equals(Object o) {
		if( o == this) 
			return true;
		if(!(o instanceof Ville)) 
			return false;
		Ville v = (Ville)o;
		return v.getNom().equals(this.getNom()) && v.getPays().getNom().equals(this.getPays().getNom());
	}

}
