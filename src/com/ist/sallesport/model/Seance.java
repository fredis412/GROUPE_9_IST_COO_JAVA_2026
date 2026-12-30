package com.ist.sallesport.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Seance implements Serializable {
    private int id;
    private String intitule;
    private LocalDate jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private int capaciteMax = 15;
    private Coach coach;
    private List<InscriptionSeance> inscriptions;

    public Seance(int id, String intitule, LocalDate jour, LocalTime heureDebut, LocalTime heureFin, Coach coach) {
        this.id = id;
        this.intitule = intitule;
        this.jour = jour;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.coach = coach;
        this.inscriptions = new ArrayList<>();
    }

    public void ajouterInscription(InscriptionSeance inscription) {
        this.inscriptions.add(inscription);
    }

   
    public int getNombreInscrits() {
        int compteur = 0;
        for (InscriptionSeance ins : inscriptions) {
            if (ins.getStatut().equals("Inscrit")) {
                compteur++;
            }
        }
        return compteur;
    }

   
    public boolean estComplete() {
        return getNombreInscrits() >= capaciteMax;
    }

   
    public int placesRestantes() {
        return capaciteMax - getNombreInscrits();
    }

    public int getId() { 
        return id; 
    }
    public String getIntitule() {
         return intitule; 
        }
    public LocalDate getJour() { 
        return jour;
     }
    public LocalTime getHeureDebut() { 
        return heureDebut;
     }
    public LocalTime getHeureFin() { 
        return heureFin;
     }
    public int getCapaciteMax() { 
        return capaciteMax;
     }
    public Coach getCoach() { 
        return coach;
     }
    public List<InscriptionSeance> getInscriptions() { 
        return inscriptions;
     }
}
