package com.ist.sallesport.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Paiement implements Serializable {
    private int id;
    private LocalDate datePaiement;
    private double montant;
    private String modePaiement;
    private Abonnement abonnement;

    public Paiement(int id, LocalDate datePaiement, double montant, String modePaiement, Abonnement abonnement) {
        this.id = id;
        this.datePaiement = datePaiement;
        this.montant = montant;
        this.modePaiement = modePaiement;
        this.abonnement = abonnement;
    }

    public String genererRecu() {
        return "Reçu N°" + id + " | Date : " + datePaiement + " | Montant : " + montant + " FCFA | Mode : " + modePaiement;
    }

    public int getId() { 
        return id;

     }
    public LocalDate getDatePaiement() {
         return datePaiement;
         }
    public double getMontant() { 
        return montant; 
    }
    public String getModePaiement() { 
        return modePaiement; 
    }
    public Abonnement getAbonnement() { 
        return abonnement; 
    }
}
