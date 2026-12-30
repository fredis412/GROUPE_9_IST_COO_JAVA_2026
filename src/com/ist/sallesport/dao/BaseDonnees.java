package com.ist.sallesport.dao;

import com.ist.sallesport.model.Abonnement;
import com.ist.sallesport.model.Coach;
import com.ist.sallesport.model.InscriptionSeance;
import com.ist.sallesport.model.Membre;
import com.ist.sallesport.model.Paiement;
import com.ist.sallesport.model.Seance;
import com.ist.sallesport.model.Utilisateur;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BaseDonnees implements Serializable {
    public List<Utilisateur> utilisateurs = new ArrayList<>();
    public List<Membre> membres = new ArrayList<>();
    public List<Coach> coachs = new ArrayList<>();
    public List<Abonnement> abonnements = new ArrayList<>();
    public List<Paiement> paiements = new ArrayList<>();
    public List<Seance> seances = new ArrayList<>();
    public List<InscriptionSeance> inscriptions = new ArrayList<>();

    public int prochainIdMembre = 1;
    public int prochainIdCoach = 1;
    public int prochainIdAbonnement = 1;
    public int prochainIdPaiement = 1;
    public int prochainIdSeance = 1;
    public int prochainIdInscription = 1;
}
