package com.sentrans.beans;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.primefaces.model.file.UploadedFile;

import com.sentrans.dao.CompagnieDAO;
import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.structure.TypeCompagnie;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.users.Poste;
import com.sentrans.metier.users.Profil;
import com.sentrans.metier.users.Role;
import com.sentrans.utils.AgentUtil;
import com.sentrans.utils.SecurityUtil;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CompSignupBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Compagnie compagnie;
    private UploadedFile file;
    private List<TypeCompagnie> listTypeCompagnies;
	private AgentCompagnie agentCompagnie;
    
	private List<Poste> postes;
	private List<Role> roles;
	private List<Profil> profiles;
	
	public CompSignupBean() {
		this.agentCompagnie = new AgentCompagnie();
		this.compagnie = new Compagnie();
		this.compagnie.setTypeCompagnie(new TypeCompagnie());
	}
	
	@PostConstruct
	public void init() {
		GenericDAO<TypeCompagnie> typeCompagnieAO = new GenericDAOImpl<>(TypeCompagnie.class);
		listTypeCompagnies = typeCompagnieAO.findAll();
		
		GenericDAO<Poste> postDAO = new GenericDAOImpl<>(Poste.class);
		GenericDAO<Role> roleDAO = new GenericDAOImpl<>(Role.class);
		GenericDAO<Profil> profilDAO = new GenericDAOImpl<>(Profil.class);
		
		postes = postDAO.findAll();
		roles = roleDAO.findAll();
		profiles = profilDAO.findAll();
		
		for(Poste p  : postes) {
			System.out.println("poste:"+p.getLibelle());
		}
	}

	public UploadedFile getFile() {
		return file;
	}

	public void setFile(UploadedFile file) {
		this.file = file;
	}

	public Compagnie getCompagnie() {
		return compagnie;
	}

	public void setCompagnie(Compagnie compagnie) {
		this.compagnie = compagnie;
	}
	
	
	public List<TypeCompagnie> getListTypeCompagnies() {
		return listTypeCompagnies;
	}

	public void setListTypeCompagnies(List<TypeCompagnie> listTypeCompagnies) {
		this.listTypeCompagnies = listTypeCompagnies;
	}
	
	
	
	public AgentCompagnie getAgentCompagnie() {
		return agentCompagnie;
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

	public void setAgentCompagnie(AgentCompagnie agentCompagnie) {
		this.agentCompagnie = agentCompagnie;
	}

	public String uploadAndGetPath() {
	    if (file != null && file.getFileName() != null) {
	        try {
	            String dossier = "C:\\projectSoutenceRessource";
	            // Générer un nom unique
	            String nomUnique = UUID.randomUUID().toString() + "_" + file.getFileName();

	            System.out.println("le nom unique:"+nomUnique);
	          // Construire le chemin de destination
	            Path destination = Paths.get(dossier, nomUnique);

	            // Copier le fichier
	            try (InputStream input = file.getInputStream()) {
	                Files.copy(input, destination, StandardCopyOption.REPLACE_EXISTING);
	            }

	           // Retourner le chemin relatif (à stocker en base)
	           return  nomUnique;

	        } catch (IOException e) {
	           e.printStackTrace();
	           return null;
	        }
	    }

	   return null; // Aucun fichier uploadé
	}

	public void valider() {

		GenericDAO<Role> roleDAO = new GenericDAOImpl<>(Role.class);
	    Role role = roleDAO.findRoleByNom("agentCompagnie");
	    this.agentCompagnie.setRole(role);
	    
		compagnie.setImg(uploadAndGetPath());
		this.agentCompagnie.setMotdepass(SecurityUtil.HashPassword(this.agentCompagnie.getMotdepass()));
		
		CompagnieDAO dao = new CompagnieDAO();
		dao.persit(compagnie, agentCompagnie);

	}
	

}
