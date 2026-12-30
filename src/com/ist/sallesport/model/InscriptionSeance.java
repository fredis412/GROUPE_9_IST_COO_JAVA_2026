package com.ist.sallesport.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class InscriptionSeance implements Serializable {
    private int id;
    private Membre membre;
    private Seance seance;
    private LocalDateTime dateInscriptionSeance;
    private String statut;

    public InscriptionSeance(int id, Membre membre, Seance seance) {
        this.id = id;
        this.membre = membre;
        this.seance = seance;
        this.dateInscriptionSeance = LocalDateTime.now();
        this.statut = "Inscrit";
    }

    
    public void annulerInscription() {
        this.statut = "Annulé";
    }

    public int getId() { 
        return id; 
    }
    public Membre getMembre() { 
        return membre;
     }
    public Seance getSeance() {
         return seance; 
        }
    public LocalDateTime getDateInscriptionSeance() {
         return dateInscriptionSeance; 
        }
    public String getStatut() {
         return statut; 
        }
}
