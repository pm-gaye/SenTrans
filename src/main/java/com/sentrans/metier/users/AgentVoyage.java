package com.sentrans.metier.users;

import jakarta.persistence.*;

@Entity
@Table(name = "agentvoy")
@IdClass(AgentVoyageId.class)
public class AgentVoyage {

    @Id
    @Column(name = "idagent")
    private int idAgent;

    @Id
    @Column(name = "idvoyage")
    private int idVoyage;
    
    @Column(name = "status")
    private String status;

    public AgentVoyage() {}

    public AgentVoyage(int idAgent, int idVoyage) {
        this.idAgent = idAgent;
        this.idVoyage = idVoyage;
    }

    public int getIdAgent() { return idAgent; }
    public void setIdAgent(int idAgent) { this.idAgent = idAgent; }

    public int getIdVoyage() { return idVoyage; }
    public void setIdVoyage(int idVoyage) { this.idVoyage = idVoyage; }
}
