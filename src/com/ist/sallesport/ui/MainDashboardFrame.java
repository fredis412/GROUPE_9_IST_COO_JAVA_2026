package com.ist.sallesport.ui;

import com.ist.sallesport.model.Abonnement;
import com.ist.sallesport.model.Coach;
import com.ist.sallesport.model.InscriptionSeance;
import com.ist.sallesport.model.Membre;
import com.ist.sallesport.model.Paiement;
import com.ist.sallesport.model.Seance;
import com.ist.sallesport.model.Utilisateur;
import com.ist.sallesport.service.SalleSportService;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class MainDashboardFrame extends JFrame {
    private SalleSportService service;
    private Utilisateur utilisateur;
    private boolean estResponsable;

    private DefaultTableModel modelMembres;
    private DefaultTableModel modelAbos;
    private DefaultTableModel modelAlertes;
    private DefaultTableModel modelCoachs;
    private DefaultTableModel modelSeances;
    private DefaultTableModel modelParticipants;

    private JComboBox<String> comboMembreAbo;
    private JComboBox<String> comboMembreSeance;
    private JComboBox<String> comboCoachSeance;
    private JComboBox<String> comboSeanceInscription;

    private JLabel lblActifs;
    private JLabel lblRecettesMois;
    private JLabel lblTotalMembres;
    private JLabel lblTotalSeances;

    public MainDashboardFrame(SalleSportService service, Utilisateur utilisateur) {
        this.service = service;
        this.utilisateur = utilisateur;
        this.estResponsable = utilisateur.getRole().equals("Responsable");

        setTitle("Gestion Salle de Sport - " + utilisateur.getLogin() + " (" + utilisateur.getRole() + ")");
        setSize(980, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
                if (new java.io.File("src/images/logo.png").exists()) {
            setIconImage(new javax.swing.ImageIcon("src/images/logo.png").getImage());
        } else if (new java.io.File("images/logo.png").exists()) {
            setIconImage(new javax.swing.ImageIcon("images/logo.png").getImage());
        }


        construireInterface();
        actualiserTout();
    }

    private void construireInterface() {
        JPanel barreHaut = new JPanel(new BorderLayout());
        barreHaut.setBackground(new Color(25, 65, 130));
        barreHaut.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel titre = new JLabel("GESTION DE SALLE DE SPORT");
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("SansSerif", Font.BOLD, 15));
        barreHaut.add(titre, BorderLayout.WEST);

        JButton btnDeconnexion = new JButton("Déconnexion (" + utilisateur.getRole() + ")");
        btnDeconnexion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginFrame(service).setVisible(true);
            }
        });
        barreHaut.add(btnDeconnexion, BorderLayout.EAST);
        add(barreHaut, BorderLayout.NORTH);

        JTabbedPane onglets = new JTabbedPane();
        onglets.addTab("1. Tableau de bord", creerOngletAccueil());
        onglets.addTab("2. Membres", creerOngletMembres());
        onglets.addTab("3. Abonnements & Alertes J-7", creerOngletAbonnements());
        onglets.addTab("4. Planning & Inscriptions", creerOngletPlanning());
        onglets.addTab("5. Coachs (Responsable)", creerOngletCoachs());
        onglets.addTab("6. Statistiques (Responsable)", creerOngletStatistiques());

        if (!estResponsable) {
            onglets.setEnabledAt(4, false);
            onglets.setEnabledAt(5, false);
        }

        add(onglets, BorderLayout.CENTER);
    }

    private JPanel creerOngletAccueil() {
        JPanel p = new JPanel(new GridLayout(2, 2, 20, 20));
        p.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        lblActifs = creerCarte("Membres Actifs", "0", new Color(34, 139, 34));
        lblRecettesMois = creerCarte("Recettes du Mois (FCFA)", "0", new Color(25, 65, 130));
        lblTotalMembres = creerCarte("Total Membres Enregistrés", "0", new Color(102, 51, 153));
        lblTotalSeances = creerCarte("Séances Planifiées", "0", new Color(204, 102, 0));

        p.add(lblActifs.getParent());
        p.add(lblRecettesMois.getParent());
        p.add(lblTotalMembres.getParent());
        p.add(lblTotalSeances.getParent());
        return p;
    }

    private JLabel creerCarte(String titre, String valeur, Color couleur) {
        JPanel carte = new JPanel(new BorderLayout());
        carte.setBorder(BorderFactory.createLineBorder(couleur, 2));
        carte.setBackground(Color.WHITE);

        JLabel lblTitre = new JLabel(titre, SwingConstants.CENTER);
        lblTitre.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTitre.setForeground(couleur);
        lblTitre.setBorder(BorderFactory.createEmptyBorder(15, 5, 5, 5));

        JLabel lblValeur = new JLabel(valeur, SwingConstants.CENTER);
        lblValeur.setFont(new Font("SansSerif", Font.BOLD, 24));

        carte.add(lblTitre, BorderLayout.NORTH);
        carte.add(lblValeur, BorderLayout.CENTER);
        return lblValeur;
    }

    private JPanel creerOngletMembres() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel haut = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JTextField txtNom = new JTextField(9);
        JTextField txtPrenom = new JTextField(9);
        JTextField txtTel = new JTextField(9);
        JButton btnAjouter = new JButton("Ajouter");

        haut.add(new JLabel("Nom :"));
        haut.add(txtNom);
        haut.add(new JLabel("Prénom :"));
        haut.add(txtPrenom);
        haut.add(new JLabel("Tél :"));
        haut.add(txtTel);
        haut.add(btnAjouter);

        JTextField txtRecherche = new JTextField(10);
        JButton btnChercher = new JButton("Rechercher");
        haut.add(new JLabel(" | Recherche :"));
        haut.add(txtRecherche);
        haut.add(btnChercher);

        btnAjouter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtNom.getText().trim().isEmpty() || txtPrenom.getText().trim().isEmpty() || txtTel.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(MainDashboardFrame.this, "Tous les champs sont obligatoires.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                service.ajouterMembre(txtNom.getText().trim(), txtPrenom.getText().trim(), txtTel.getText().trim());
                txtNom.setText("");
                txtPrenom.setText("");
                txtTel.setText("");
                actualiserTout();
                JOptionPane.showMessageDialog(MainDashboardFrame.this, "Membre enregistré !");
            }
        });

        btnChercher.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String mot = txtRecherche.getText().toLowerCase().trim();
                modelMembres.setRowCount(0);
                for (Membre m : service.getMembres()) {
                    if (m.getNom().toLowerCase().contains(mot) || m.getPrenom().toLowerCase().contains(mot) || m.getTelephone().contains(mot)) {
                        String etat = m.aAbonnementValide() ? "Actif" : "Inactif";
                        modelMembres.addRow(new Object[]{m.getId(), m.getNom(), m.getPrenom(), m.getTelephone(), m.getDateInscription(), etat});
                    }
                }
            }
        });

        modelMembres = new DefaultTableModel(new String[]{"ID", "Nom", "Prénom", "Téléphone", "Date Inscription", "Statut"}, 0);
        panel.add(haut, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modelMembres)), BorderLayout.CENTER);
        return panel;
    }

    private JPanel creerOngletAbonnements() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        comboMembreAbo = new JComboBox<>();
        JComboBox<String> comboFormule = new JComboBox<>(new String[]{"Mensuelle", "Trimestrielle", "Annuelle"});
        JComboBox<String> comboMode = new JComboBox<>(new String[]{"Espèces", "Orange Money", "Moov Money"});
        JButton btnValider = new JButton("Souscrire / Renouveler & Payer");

        form.add(new JLabel("Membre :"));
        form.add(comboMembreAbo);
        form.add(new JLabel("Formule :"));
        form.add(comboFormule);
        form.add(new JLabel("Mode :"));
        form.add(comboMode);
        form.add(btnValider);

        btnValider.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = comboMembreAbo.getSelectedIndex();
                if (index < 0) {
                    JOptionPane.showMessageDialog(MainDashboardFrame.this, "Sélectionnez un membre.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Membre membreChoisi = service.getMembres().get(index);
                String formule = (String) comboFormule.getSelectedItem();
                String mode = (String) comboMode.getSelectedItem();

                Paiement recu = service.souscrireAbonnement(membreChoisi, formule, LocalDate.now(), mode);
                actualiserTout();
                JOptionPane.showMessageDialog(MainDashboardFrame.this, "Abonnement validé !\n" + recu.genererRecu());
}
});
JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
modelAbos = new DefaultTableModel(new String[]{"ID", "Membre", "Formule", "Début", "Fin", "Montant (FCFA)", "Statut"}, 0);
JPanel pHaut = new JPanel(new BorderLayout());
pHaut.add(new JLabel("Historique des abonnements :"), BorderLayout.NORTH);
pHaut.add(new JScrollPane(new JTable(modelAbos)), BorderLayout.CENTER);
modelAlertes = new DefaultTableModel(new String[]{"ID", "Membre", "Téléphone", "Date Inscription"}, 0);
JPanel pBas = new JPanel(new BorderLayout());
JLabel lblAlerte = new JLabel("ALERTE : Membres dont l'abonnement expire dans 7 jours ou moins :");
lblAlerte.setForeground(Color.RED);
lblAlerte.setFont(new Font("SansSerif", Font.BOLD, 12));
pBas.add(lblAlerte, BorderLayout.NORTH);
pBas.add(new JScrollPane(new JTable(modelAlertes)), BorderLayout.CENTER);
split.setTopComponent(pHaut);
split.setBottomComponent(pBas);
split.setDividerLocation(240);
panel.add(form, BorderLayout.NORTH);
panel.add(split, BorderLayout.CENTER);
return panel;
}
private JPanel creerOngletPlanning() {
JPanel panel = new JPanel(new BorderLayout(10, 10));
panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
JPanel pPlan = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
pPlan.setBorder(BorderFactory.createTitledBorder("Planifier une séance (Responsable)"));
JTextField txtCours = new JTextField(10);
comboCoachSeance = new JComboBox<>();
JTextField txtDate = new JTextField(LocalDate.now().toString(), 8);
JTextField txtDebut = new JTextField("17:00", 5);
JTextField txtFin = new JTextField("18:00", 5);
JButton btnAjouterSeance = new JButton("Ajouter Séance");
btnAjouterSeance.setEnabled(estResponsable);
pPlan.add(new JLabel("Cours :"));
pPlan.add(txtCours);
pPlan.add(new JLabel("Coach :"));
pPlan.add(comboCoachSeance);
pPlan.add(new JLabel("Date :"));
pPlan.add(txtDate);
pPlan.add(new JLabel("Début :"));
pPlan.add(txtDebut);
pPlan.add(new JLabel("Fin :"));
pPlan.add(txtFin);
pPlan.add(btnAjouterSeance);
btnAjouterSeance.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
try {
int indexCoach = comboCoachSeance.getSelectedIndex();
if (txtCours.getText().trim().isEmpty() || indexCoach < 0) {
JOptionPane.showMessageDialog(MainDashboardFrame.this, "Remplissez tous les champs.", "Erreur", JOptionPane.ERROR_MESSAGE);
return;
}
Coach coachChoisi = service.getCoachs().get(indexCoach);
LocalDate jour = LocalDate.parse(txtDate.getText().trim());
LocalTime debut = LocalTime.parse(txtDebut.getText().trim());
LocalTime fin = LocalTime.parse(txtFin.getText().trim());
String resultat = service.planifierSeance(txtCours.getText().trim(), jour, debut, fin, coachChoisi);
if (resultat.equals("OK")) {
txtCours.setText("");
actualiserTout();
JOptionPane.showMessageDialog(MainDashboardFrame.this, "Séance ajoutée au planning !");
} else {
JOptionPane.showMessageDialog(MainDashboardFrame.this, resultat, "Conflit", JOptionPane.ERROR_MESSAGE);
}
} catch (Exception ex) {
JOptionPane.showMessageDialog(MainDashboardFrame.this, "Format de date (AAAA-MM-JJ) ou d'heure (HH:MM) invalide.", "Erreur", JOptionPane.ERROR_MESSAGE);
}
}
});
modelSeances = new DefaultTableModel(new String[]{"ID", "Cours", "Coach", "Date", "Horaire", "Inscrits / Max", "Places Restantes"}, 0);
JScrollPane scrollSeances = new JScrollPane(new JTable(modelSeances));
JPanel pBas = new JPanel(new BorderLayout(5, 5));
pBas.setBorder(BorderFactory.createTitledBorder("Inscrire un membre à une séance & Liste des participants"));
JPanel pFormInsc = new JPanel(new FlowLayout(FlowLayout.LEFT));
comboSeanceInscription = new JComboBox<>();
comboMembreSeance = new JComboBox<>();
JButton btnInscrire = new JButton("Inscrire le membre");
JButton btnParticipants = new JButton("Voir les participants");
pFormInsc.add(new JLabel("Séance :"));
pFormInsc.add(comboSeanceInscription);
pFormInsc.add(new JLabel("Membre :"));
pFormInsc.add(comboMembreSeance);
pFormInsc.add(btnInscrire);
pFormInsc.add(btnParticipants);
btnInscrire.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
int idxSeance = comboSeanceInscription.getSelectedIndex();
int idxMembre = comboMembreSeance.getSelectedIndex();
if (idxSeance < 0 || idxMembre < 0) {
return;
}
Seance s = service.getSeances().get(idxSeance);
Membre m = service.getMembres().get(idxMembre);
String resultat = service.inscrireMembreASeance(m, s);
if (resultat.equals("OK")) {
actualiserTout();
afficherParticipants(s);
JOptionPane.showMessageDialog(MainDashboardFrame.this, "Membre inscrit avec succès !");
} else {
JOptionPane.showMessageDialog(MainDashboardFrame.this, resultat, "Inscription refusée", JOptionPane.ERROR_MESSAGE);
}
}
});
btnParticipants.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
int idxSeance = comboSeanceInscription.getSelectedIndex();
if (idxSeance >= 0) {
afficherParticipants(service.getSeances().get(idxSeance));
}
}
});
modelParticipants = new DefaultTableModel(new String[]{"ID", "Nom", "Prénom", "Téléphone", "Statut"}, 0);
JScrollPane scrollPart = new JScrollPane(new JTable(modelParticipants));
scrollPart.setPreferredSize(new Dimension(800, 115));
pBas.add(pFormInsc, BorderLayout.NORTH);
pBas.add(scrollPart, BorderLayout.CENTER);
panel.add(pPlan, BorderLayout.NORTH);
panel.add(scrollSeances, BorderLayout.CENTER);
panel.add(pBas, BorderLayout.SOUTH);
return panel;
}
private JPanel creerOngletCoachs() {
JPanel panel = new JPanel(new BorderLayout(10, 10));
panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
JTextField txtNom = new JTextField(10);
JTextField txtPrenom = new JTextField(10);
JTextField txtTel = new JTextField(10);
JTextField txtSpec = new JTextField(12);
JButton btnAjouter = new JButton("Ajouter Coach");
form.add(new JLabel("Nom :"));
form.add(txtNom);
form.add(new JLabel("Prénom :"));
form.add(txtPrenom);
form.add(new JLabel("Téléphone :"));
form.add(txtTel);
form.add(new JLabel("Spécialité :"));
form.add(txtSpec);
form.add(btnAjouter);
btnAjouter.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
if (txtNom.getText().trim().isEmpty() || txtPrenom.getText().trim().isEmpty() || txtSpec.getText().trim().isEmpty()) {
JOptionPane.showMessageDialog(MainDashboardFrame.this, "Remplissez les champs obligatoires.", "Erreur", JOptionPane.ERROR_MESSAGE);
return;
}
service.ajouterCoach(txtNom.getText().trim(), txtPrenom.getText().trim(), txtTel.getText().trim(), txtSpec.getText().trim());
txtNom.setText("");
txtPrenom.setText("");
txtTel.setText("");
txtSpec.setText("");
actualiserTout();
JOptionPane.showMessageDialog(MainDashboardFrame.this, "Coach ajouté !");
}
});
modelCoachs = new DefaultTableModel(new String[]{"ID", "Nom", "Prénom", "Téléphone", "Spécialité"}, 0);
panel.add(form, BorderLayout.NORTH);
panel.add(new JScrollPane(new JTable(modelCoachs)), BorderLayout.CENTER);
return panel;
}
private JPanel creerOngletStatistiques() {
JPanel panel = new JPanel(new BorderLayout(15, 15));
panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
JTextArea zone = new JTextArea();
zone.setEditable(false);
zone.setFont(new Font("Monospaced", Font.PLAIN, 15));
JButton btnActualiser = new JButton("Actualiser les statistiques");
btnActualiser.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
actualiserTout();
String seanceTop = "Aucune séance";
int maxInscrits = -1;
for (Seance s : service.getSeances()) {
if (s.getNombreInscrits() > maxInscrits) {
maxInscrits = s.getNombreInscrits();
seanceTop = s.getIntitule() + " (" + maxInscrits + " inscrits)";
}
}
zone.setText(
"====================================================\n" +
"       STATISTIQUES DE LA SALLE DE SPORT            \n" +
"====================================================\n\n" +
"• Total des membres enregistrés : " + service.getMembres().size() + "\n" +
"• Membres actifs (abonnés)      : " + service.getNombreMembresActifs() + "\n" +
"• Expirations sous 7 jours      : " + service.getMembresExpirationSous7Jours().size() + "\n\n" +
"• Recettes du mois en cours     : " + service.getRecettesDuMois() + " FCFA\n" +
"• Séance la plus demandée       : " + seanceTop + "\n"
);
}
});
btnActualiser.doClick();
panel.add(btnActualiser, BorderLayout.NORTH);
panel.add(new JScrollPane(zone), BorderLayout.CENTER);
return panel;
}
private void actualiserTout() {
modelMembres.setRowCount(0);
comboMembreAbo.removeAllItems();
comboMembreSeance.removeAllItems();
for (Membre m : service.getMembres()) {
String etat = m.aAbonnementValide() ? "Actif" : "Inactif";
modelMembres.addRow(new Object[]{m.getId(), m.getNom(), m.getPrenom(), m.getTelephone(), m.getDateInscription(), etat});
comboMembreAbo.addItem(m.getNomComplet() + " (" + m.getTelephone() + ")");
comboMembreSeance.addItem(m.getNomComplet());
}
modelAbos.setRowCount(0);
for (Abonnement a : service.getAbonnements()) {
String statut = a.estValide() ? "Valide" : "Expiré";
modelAbos.addRow(new Object[]{a.getId(), a.getMembre().getNomComplet(), a.getLibelle(), a.getDateDebut(), a.getDateFin(), a.getPrix(), statut});
}
modelAlertes.setRowCount(0);
for (Membre m : service.getMembresExpirationSous7Jours()) {
modelAlertes.addRow(new Object[]{m.getId(), m.getNomComplet(), m.getTelephone(), m.getDateInscription()});
}
modelCoachs.setRowCount(0);
comboCoachSeance.removeAllItems();
for (Coach c : service.getCoachs()) {
modelCoachs.addRow(new Object[]{c.getId(), c.getNom(), c.getPrenom(), c.getTelephone(), c.getSpecialite()});
comboCoachSeance.addItem(c.getNomComplet() + " - " + c.getSpecialite());
}
modelSeances.setRowCount(0);
comboSeanceInscription.removeAllItems();
for (Seance s : service.getSeances()) {
modelSeances.addRow(new Object[]{
s.getId(), s.getIntitule(), s.getCoach().getNomComplet(),
s.getJour(), s.getHeureDebut() + " - " + s.getHeureFin(),
s.getNombreInscrits() + " / " + s.getCapaciteMax(), s.placesRestantes()
});
comboSeanceInscription.addItem(s.getIntitule() + " (" + s.getJour() + " " + s.getHeureDebut() + ")");
}
lblActifs.setText(String.valueOf(service.getNombreMembresActifs()));
lblRecettesMois.setText(service.getRecettesDuMois() + " FCFA");
lblTotalMembres.setText(String.valueOf(service.getMembres().size()));
lblTotalSeances.setText(String.valueOf(service.getSeances().size()));
}
    private void afficherParticipants(Seance s) {
        modelParticipants.setRowCount(0);
        List<InscriptionSeance> liste = s.getInscriptions();
        for (InscriptionSeance ins : liste) {
            if (ins.getStatut().equals("Inscrit")) {
                Membre m = ins.getMembre();
                modelParticipants.addRow(new Object[]{m.getId(), m.getNom(), m.getPrenom(), m.getTelephone(), ins.getStatut()});
            }
        }
    }
}
