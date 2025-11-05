package com.sentrans.metier.users;

import java.io.Serializable;
import java.util.Objects;

public class AgentVoyageId implements Serializable {
	private static final long serialVersionUID = 1L;
	private Long idAgent;
    private Long idVoyage;

    public AgentVoyageId() {}

    public AgentVoyageId(Long idAgent, Long idVoyage) {
        this.idAgent = idAgent;
        this.idVoyage = idVoyage;
    }

    // ⚠️ Important : equals() et hashCode() obligatoires
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AgentVoyageId)) return false;
        AgentVoyageId that = (AgentVoyageId) o;
        return Objects.equals(idAgent, that.idAgent) &&
               Objects.equals(idVoyage, that.idVoyage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAgent, idVoyage);
    }

    // getters & setters
    public Long getIdAgent() { return idAgent; }
    public void setIdAgent(Long idAgent) { this.idAgent = idAgent; }

    public Long getIdVoyage() { return idVoyage; }
    public void setIdVoyage(Long idVoyage) { this.idVoyage = idVoyage; }
}
