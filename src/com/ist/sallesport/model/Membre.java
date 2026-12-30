package com.ist.sallesport.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Membre extends Personne {
    private LocalDate dateInscription;
    private boolean actif;
    private List<Abonnement> abonnements;

    public Membre(int id, String nom, String prenom, String telephone, LocalDate dateInscription) {
        super(id, nom, prenom, telephone);
        this.dateInscription = dateInscription;
        this.actif = false;
        this.abonnements = new ArrayList<>();
    }

    public void ajouterAbonnement(Abonnement abonnement) {
        this.abonnements.add(abonnement);
        if (abonnement.estValide()) {
            this.actif = true;
        }
    }

    
    public boolean aAbonnementValide() {
        for (Abonnement a : abonnements) {
            if (a.estValide()) {
                return true;
            }
        }
        return false;
    }

  
    public boolean expireDans7Jours() {
        for (Abonnement a : abonnements) {
            long restants = a.joursRestants();
            if (a.estValide() && restants >= 0 && restants <= 7) {
                return true;
            }
        }
        return false;
    }

    public LocalDate getDateInscription() { 
        return dateInscription; 
    }
    public void setDateInscription(LocalDate dateInscription) {
         this.dateInscription = dateInscription;
         }
    public boolean isActif() { 
        return actif;
     }
    public void setActif(boolean actif) {
         this.actif = actif;
         }
    public List<Abonnement> getAbonnements() {
         return abonnements; 
        }
}
