package com.ist.sallesport.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Coach extends Personne {
    private String specialite;
    private List<Seance> seances;

    public Coach(int id, String nom, String prenom, String telephone, String specialite) {
        super(id, nom, prenom, telephone);
        this.specialite = specialite;
        this.seances = new ArrayList<>();
    }

    public void ajouterSeance(Seance seance) {
        this.seances.add(seance);
    }

    
    public boolean estDisponible(LocalDate jour, LocalTime debut, LocalTime fin) {
        for (Seance s : seances) {
            if (s.getJour().equals(jour)) {
                if (debut.isBefore(s.getHeureFin()) && fin.isAfter(s.getHeureDebut())) {
                    return false; 
                }
            }
        }
        return true;
    }

    public String getSpecialite() { 
        return specialite;

     }
    public void setSpecialite(String specialite) { 
        this.specialite = specialite; 

    }
    public List<Seance> getSeances() { 
        return seances;

     }
}
