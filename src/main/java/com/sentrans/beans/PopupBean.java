package com.sentrans.beans;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("popupBean")
@ViewScoped
public class PopupBean implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
    private String email;

    public void prepareForm() {
        // You can reset form fields or load data here
    }

    public void submit() {
        // Handle form submission
        System.out.println("Submitted: " + name + ", " + email);
        // Add business logic here
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
