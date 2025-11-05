package com.sentrans.beans;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.primefaces.model.file.UploadedFile;

import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.metier.users.Profil;
import com.sentrans.metier.users.Role;
import com.sentrans.metier.users.Voyageur;
import com.sentrans.utils.SecurityUtil;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@RequestScoped
@Named
public class SignupBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Voyageur voyageur = new Voyageur();
	
    private UploadedFile file;

	public UploadedFile getFile() {
		return file;
	}
	public void setFile(UploadedFile file) {
		this.file = file;
	}
	public Voyageur getVoyageur() {
		return voyageur;
	}
	public void setVoyageur(Voyageur voyageur) {
		this.voyageur = voyageur;
	}
	
//	public String uploadAndGetPath() {
//	    if (file != null && file.getFileName() != null) {
//	        try {
//	            String dossier = "C:\\projectSoutenceRessource";
//	            // Générer un nom unique
//	            String nomUnique = UUID.randomUUID().toString() + "_" + file.getFileName();
//                System.out.println("le nom unique:"+nomUnique);
//	            // Construire le chemin de destination
//	            Path destination = Paths.get(dossier, nomUnique);
//
//	            // Copier le fichier
//	            try (InputStream input = file.getInputStream()) {
//	                Files.copy(input, destination, StandardCopyOption.REPLACE_EXISTING);
//	            }
//
//	            // Retourner le chemin relatif (à stocker en base)
//	            return "uploads/" + nomUnique;
//
//	        } catch (IOException e) {
//	            e.printStackTrace();
//	            return null;
//	        }
//	    }
//
//	    return null; // Aucun fichier uploadé
//	}

	public void valider() {
		System.out.println("this is just a test");
		System.out.println("-Prenom:"+this.voyageur.getNom());
		System.out.println("-Nom:"+this.voyageur.getPrenom());
		System.out.println("-login:"+this.voyageur.getLogin());
		System.out.println("telephone:"+this.voyageur.getTelephone());
		System.out.println("-sex:"+this.voyageur.getSex());
		System.out.println("-img path:"+this.voyageur.getImg());

		GenericDAO<Voyageur> voyageurDao = new GenericDAOImpl<>(Voyageur.class);
		GenericDAO<Role> roleDao = new GenericDAOImpl<>(Role.class);
		GenericDAO<Profil> profilDao = new GenericDAOImpl<>(Profil.class);
		
		this.voyageur.setProfil(profilDao.findByLibelle("voyageur"));
		this.voyageur.setRole(roleDao.findRoleByNom("voyageur"));
		
		this.voyageur.setMotdepass(SecurityUtil.HashPassword(this.voyageur.getMotdepass()));
//		System.out.println("le chemin:"+uploadAndGetPath());
//		this.voyageur.setImg(uploadAndGetPath());
		voyageurDao.persist(voyageur);
		System.out.println("well persisted!");
		this.voyageur = null;
		


	}
	
	

}
