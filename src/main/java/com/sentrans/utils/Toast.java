package com.sentrans.utils;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

public class Toast {
	public void confirAction(String summary, String detail) {
		FacesContext.getCurrentInstance().
        addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail));
	}
	public void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().
                addMessage(null, new FacesMessage(severity, summary, detail));
    }

    public void showInfo() {
        addMessage(FacesMessage.SEVERITY_INFO, "Info Message", "Message Content");
    }

}
