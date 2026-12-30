package com.ist.sallesport.model;

import java.time.LocalDate;

public class AbonnementMensuel extends Abonnement {
    private int dureeMois = 1;

    public AbonnementMensuel(int id, LocalDate dateDebut, Membre membre) {
       
        super(id, "Mensuelle", dateDebut, 15000, membre);
    }

       public LocalDate calculerDateFin() {
        return dateDebut.plusMonths(1);
    }


    public int getDureeMois() {
        return dureeMois;
    }
}
