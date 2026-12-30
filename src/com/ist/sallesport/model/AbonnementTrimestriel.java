package com.ist.sallesport.model;

import java.time.LocalDate;


public class AbonnementTrimestriel extends Abonnement {
    private int dureeMois = 3;

    public AbonnementTrimestriel(int id, LocalDate dateDebut, Membre membre) {
        super(id, "Trimestrielle", dateDebut, 40000, membre);
    }

       public LocalDate calculerDateFin() {
        return dateDebut.plusMonths(3);
    }


    public int getDureeMois() {
        return dureeMois;
    }
}
