package com.ist.sallesport.service;

import com.ist.sallesport.dao.BaseDonnees;
import com.ist.sallesport.dao.SalleSportDAO;
import com.ist.sallesport.model.Abonnement;
import com.ist.sallesport.model.AbonnementAnnuel;
import com.ist.sallesport.model.AbonnementMensuel;
import com.ist.sallesport.model.AbonnementTrimestriel;
import com.ist.sallesport.model.Coach;
import com.ist.sallesport.model.InscriptionSeance;
import com.ist.sallesport.model.Membre;
import com.ist.sallesport.model.Paiement;
import com.ist.sallesport.model.Seance;
import com.ist.sallesport.model.Utilisateur;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SalleSportService {
    private SalleSportDAO dao;
    private BaseDonnees base;

    public SalleSportService() {
        this.dao = new SalleSportDAO();
        this.base = dao.charger();
    }

    public Utilisateur authentifier(String login, String motDePasse) {
        for (Utilisateur u : base.utilisateurs) {
            if (u.authentifier(login, motDePasse)) {
                return u;
            }
        }
        return null;
    }

    public Membre ajouterMembre(String nom, String prenom, String telephone) {
        Membre membre = new Membre(base.prochainIdMembre++, nom, prenom, telephone, LocalDate.now());
        base.membres.add(membre);
        dao.sauvegarder(base);
        return membre;
    }

    public Coach ajouterCoach(String nom, String prenom, String telephone, String specialite) {
        Coach coach = new Coach(base.prochainIdCoach++, nom, prenom, telephone, specialite);
        base.coachs.add(coach);
        dao.sauvegarder(base);
        return coach;
    }

    // Règles 1 et 5 : tarifs fixes (15 000 / 40 000 / 120 000) + paiement automatique
    public Paiement souscrireAbonnement(Membre membre, String formule, LocalDate dateDebut, String modePaiement) {
        Abonnement abo;
        if (formule.equals("Trimestrielle")) {
            abo = new AbonnementTrimestriel(base.prochainIdAbonnement++, dateDebut, membre);
        } else if (formule.equals("Annuelle")) {
            abo = new AbonnementAnnuel(base.prochainIdAbonnement++, dateDebut, membre);
        } else {
            abo = new AbonnementMensuel(base.prochainIdAbonnement++, dateDebut, membre);
        }

        membre.ajouterAbonnement(abo);
        base.abonnements.add(abo);

        Paiement paiement = new Paiement(base.prochainIdPaiement++, LocalDate.now(), abo.getPrix(), modePaiement, abo);
        abo.ajouterPaiement(paiement);
        base.paiements.add(paiement);

        dao.sauvegarder(base);
        return paiement;
    }

   
    public String planifierSeance(String intitule, LocalDate jour, LocalTime debut, LocalTime fin, Coach coach) {
        if (!fin.isAfter(debut)) {
            return "L'heure de fin doit être après l'heure de début.";
        }
        if (!coach.estDisponible(jour, debut, fin)) {
            return "Conflit horaire : ce coach a déjà une séance sur ce créneau.";
        }

        Seance seance = new Seance(base.prochainIdSeance++, intitule, jour, debut, fin, coach);
        coach.ajouterSeance(seance);
        base.seances.add(seance);
        dao.sauvegarder(base);
        return "OK";
    }

    
    public String inscrireMembreASeance(Membre membre, Seance seance) {
        if (!membre.aAbonnementValide()) {
            return "Inscription refusée : le membre n'a pas d'abonnement valide.";
        }
        if (seance.estComplete()) {
            return "Inscription refusée : la séance est complète (15 places max).";
        }
        for (InscriptionSeance ins : base.inscriptions) {
            if (ins.getMembre().getId() == membre.getId()
                    && ins.getSeance().getId() == seance.getId()
                    && ins.getStatut().equals("Inscrit")) {
                return "Ce membre est déjà inscrit à cette séance.";
            }
        }

        InscriptionSeance ins = new InscriptionSeance(base.prochainIdInscription++, membre, seance);
        seance.ajouterInscription(ins);
        base.inscriptions.add(ins);
        dao.sauvegarder(base);
        return "OK";
    }

    public List<Membre> getMembres() { return base.membres; }
    public List<Coach> getCoachs() { return base.coachs; }
    public List<Abonnement> getAbonnements() { return base.abonnements; }
    public List<Paiement> getPaiements() { return base.paiements; }
    public List<Seance> getSeances() { return base.seances; }

    public List<Membre> getMembresExpirationSous7Jours() {
        List<Membre> resultat = new ArrayList<>();
        for (Membre m : base.membres) {
            if (m.expireDans7Jours()) {
                resultat.add(m);
            }
        }
        return resultat;
    }

    public int getNombreMembresActifs() {
        int total = 0;
        for (Membre m : base.membres) {
            if (m.aAbonnementValide()) {
                total++;
            }
        }
        return total;
    }

    public double getRecettesDuMois() {
        LocalDate aujourdhui = LocalDate.now();
        double total = 0;
        for (Paiement p : base.paiements) {
            if (p.getDatePaiement().getMonth() == aujourdhui.getMonth()
                    && p.getDatePaiement().getYear() == aujourdhui.getYear()) {
                total = total + p.getMontant();
            }
        }
        return total;
    }
}
