package com.sentrans.beans;

import java.io.Serializable;

import com.sentrans.dao.PersonneDAO;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.users.Personne;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpSession;

@SessionScoped
@Named
public class LoginBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String login;
	private String password;
	private boolean loggedIn;
	private Personne connectedPerson;
	
	public String logPersonne() {
		
    	PersonneDAO dao = new PersonneDAO();
    	
    	connectedPerson = dao.connectPersonne(login, password);
    	if(connectedPerson != null) {
    		System.out.println("personne trouvee. avec comme role:"+connectedPerson.getRole().getNom());
			FacesContext context = FacesContext.getCurrentInstance();
			HttpSession session = (HttpSession)context.getExternalContext().getSession(true);
			session.setAttribute("connectedPerson", connectedPerson);
			
			this.loggedIn = true;
			
    		if(connectedPerson.getProfil().getLibelle().equals("compSuperAdmin") || connectedPerson.getProfil().getLibelle().equals("adminCompagnie")) {
           	    return "compagnie/gestion/pages/Voyage.xhtml?faces-redirect=true";
    		}
    		if(connectedPerson.getProfil().getLibelle().equals("voyageur"))
    				return "home.xhtml?faces-redirect=true";
    		
    		if(connectedPerson.getProfil().getLibelle().equals("adminSystem"))
				return "admin/index.xhtml?faces-redirect=true";
    		
				return "agentCompagnie/home.xhtml?faces-redirect=true";
    		
    	}else {
    		FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "utilisateur inexistant! mot de pass ou login incorrect", null));
    		         return null;
    	}	
    }
	
	public String logout() {
		System.out.println("about to logout.");
        FacesContext context = FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(false); // false = ne crée pas de nouvelle session
        if (session != null) {
            session.invalidate(); 
            this.loggedIn = false;
        }
        connectedPerson = null; 
        return "/login.xhtml?faces-redirect=true"; 
    }
	
	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Personne getConnectedPerson() {
		return connectedPerson;
	}

	public void setConnectedPerson(Personne connectedPerson) {
		this.connectedPerson = connectedPerson;
	}

	public boolean isLoggedIn() {
		return loggedIn;
	}


	
	

}
