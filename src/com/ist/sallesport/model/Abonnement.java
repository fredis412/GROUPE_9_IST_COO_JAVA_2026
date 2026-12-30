package com.ist.sallesport.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public abstract class Abonnement implements Serializable {
    protected int id;
    protected String libelle;
    protected LocalDate dateDebut;
    protected LocalDate dateFin;
    protected double prix;
    protected Membre membre;
    protected List<Paiement> paiements;

    public Abonnement(int id, String libelle, LocalDate dateDebut, double prix, Membre membre) {
        this.id = id;
        this.libelle = libelle;
        this.dateDebut = dateDebut;
        this.prix = prix;
        this.membre = membre;
        this.paiements = new ArrayList<>();
        this.dateFin = calculerDateFin();
    }

    public void ajouterPaiement(Paiement paiement) {
        this.paiements.add(paiement);
    }


    public abstract LocalDate calculerDateFin();

   
    public boolean estValide() {
        LocalDate aujourdhui = LocalDate.now();
        if (aujourdhui.isBefore(dateDebut) || aujourdhui.isAfter(dateFin)) {
            return false;
        } else {
            return true;
        }
    }

    
    public long joursRestants() {
        return ChronoUnit.DAYS.between(LocalDate.now(), dateFin);
    }

    public int getId() { return id; 

    }
    public void setId(int id) { this.id = id;

     }
    public String getLibelle() { return libelle; 

    }
    public void setLibelle(String libelle) { this.libelle = libelle;

     }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; 

    }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; 

    }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix;

     }
    public Membre getMembre() { return membre; 

    }
    public void setMembre(Membre membre) { this.membre = membre; 

    }
    public List<Paiement> getPaiements() { return paiements; 
        
    }
}
