package com.ist.sallesport.dao;

import com.ist.sallesport.model.AbonnementMensuel;
import com.ist.sallesport.model.Coach;
import com.ist.sallesport.model.Membre;
import com.ist.sallesport.model.Paiement;
import com.ist.sallesport.model.Seance;
import com.ist.sallesport.model.Utilisateur;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.LocalTime;

public class SalleSportDAO {
    private String fichierData = "sallesport_data.dat";

    public BaseDonnees charger() {
        File fichier = new File(fichierData);
        if (!fichier.exists()) {
            BaseDonnees base = creerDonneesInitiales();
            sauvegarder(base);
            return base;
        }

        try {
            FileInputStream fis = new FileInputStream(fichier);
            ObjectInputStream ois = new ObjectInputStream(fis);
            BaseDonnees base = (BaseDonnees) ois.readObject();
            ois.close();
            fis.close();
            return base;
        } catch (Exception e) {
            System.out.println("Erreur chargement : " + e.getMessage());
            return creerDonneesInitiales();
        }
    }

    public void sauvegarder(BaseDonnees base) {
        try {
            FileOutputStream fos = new FileOutputStream(fichierData);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(base);
            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Erreur sauvegarde : " + e.getMessage());
        }
    }

    private BaseDonnees creerDonneesInitiales() {
        BaseDonnees base = new BaseDonnees();

        base.utilisateurs.add(new Utilisateur(1, "agent", "1234", "Agent d'accueil"));
        base.utilisateurs.add(new Utilisateur(2, "responsable", "admin", "Responsable"));

        Coach coach1 = new Coach(base.prochainIdCoach++, "KABORE", "Moussa", "70112233", "Fitness");
        Coach coach2 = new Coach(base.prochainIdCoach++, "SAWADOGO", "Awa", "76445566", "Yoga");
        base.coachs.add(coach1);
        base.coachs.add(coach2);

        Membre membre1 = new Membre(base.prochainIdMembre++, "OUEDRAOGO", "Issa", "78001122", LocalDate.now().minusDays(10));
        Membre membre2 = new Membre(base.prochainIdMembre++, "ZONGO", "Fatou", "75334455", LocalDate.now().minusDays(25));
        base.membres.add(membre1);
        base.membres.add(membre2);

        AbonnementMensuel abo1 = new AbonnementMensuel(base.prochainIdAbonnement++, LocalDate.now().minusDays(10), membre1);
        membre1.ajouterAbonnement(abo1);
        base.abonnements.add(abo1);

        Paiement p1 = new Paiement(base.prochainIdPaiement++, LocalDate.now().minusDays(10), abo1.getPrix(), "Espèces", abo1);
        abo1.ajouterPaiement(p1);
        base.paiements.add(p1);

        Seance s1 = new Seance(base.prochainIdSeance++, "Cardio Matinal", LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(9, 30), coach1);
        coach1.ajouterSeance(s1);
        base.seances.add(s1);

        return base;
    }
}
