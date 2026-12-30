package com.ist.sallesport.model;

import java.time.LocalDate;


public class AbonnementAnnuel extends Abonnement {
    private int dureeMois = 12;

    public AbonnementAnnuel(int id, LocalDate dateDebut, Membre membre) {
        super(id, "Annuelle", dateDebut, 120000, membre);
    }

    
        public LocalDate calculerDateFin() {
        return dateDebut.plusMonths(12);
    }

    public int getDureeMois() {
        return dureeMois;
    }
}
