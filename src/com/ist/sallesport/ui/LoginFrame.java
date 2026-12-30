package com.ist.sallesport.ui;

import com.ist.sallesport.model.Utilisateur;
import com.ist.sallesport.service.SalleSportService;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {
    private SalleSportService service;
    private JTextField champLogin;
    private JPasswordField champMotDePasse;

    public LoginFrame(SalleSportService service) {
        this.service = service;

        setTitle("Gestion de Salle de Sport - Connexion");
        setSize(420, 310);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        if (new java.io.File("src/images/logo.png").exists()) {
        setIconImage(new javax.swing.ImageIcon("src/images/logo.png").getImage());
        } else if (new java.io.File("images/logo.png").exists()) {
            setIconImage(new javax.swing.ImageIcon("images/logo.png").getImage());
        }


        construireInterface();
    }

    private void construireInterface() {
        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel titre = new JLabel("GESTION DE SALLE DE SPORT", SwingConstants.CENTER);
        titre.setFont(new Font("SansSerif", Font.BOLD, 16));
        titre.setForeground(new Color(25, 65, 130));

        ImageIcon iconeOriginale = null;
        URL urlRessource = getClass().getResource("/images/logo.png");
        if (urlRessource != null) {
            iconeOriginale = new ImageIcon(urlRessource);
        } else if (new File("images/logo.png").exists()) {
            iconeOriginale = new ImageIcon("images/logo.png");
        } else if (new File("src/images/logo.png").exists()) {
            iconeOriginale = new ImageIcon("src/images/logo.png");
        }

        if (iconeOriginale != null) {
            Image imageRedimensionnee = iconeOriginale.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            titre.setIcon(new ImageIcon(imageRedimensionnee));
            titre.setHorizontalTextPosition(SwingConstants.CENTER);
            titre.setVerticalTextPosition(SwingConstants.BOTTOM);
        }

        panneauPrincipal.add(titre, BorderLayout.NORTH);

        JPanel formulaire = new JPanel(new GridLayout(2, 2, 10, 12));
        formulaire.add(new JLabel("Identifiant :"));
        champLogin = new JTextField();
        formulaire.add(champLogin);

        formulaire.add(new JLabel("Mot de passe :"));
        champMotDePasse = new JPasswordField();
        formulaire.add(champMotDePasse);
        panneauPrincipal.add(formulaire, BorderLayout.CENTER);

        JButton boutonConnexion = new JButton("Se connecter");
        boutonConnexion.setFont(new Font("SansSerif", Font.BOLD, 13));
        boutonConnexion.setForeground(new Color(25, 65, 130));
        boutonConnexion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                verifierConnexion();
            }
        });
        getRootPane().setDefaultButton(boutonConnexion);

        JPanel bas = new JPanel(new BorderLayout(0, 6));
        bas.add(boutonConnexion, BorderLayout.CENTER);
       
        panneauPrincipal.add(bas, BorderLayout.SOUTH);
        add(panneauPrincipal);
    }

    private void verifierConnexion() {
        String login = champLogin.getText();
        String mdp = new String(champMotDePasse.getPassword());

        Utilisateur utilisateur = service.authentifier(login, mdp);
        if (utilisateur != null) {
            dispose();
            MainDashboardFrame tableauDeBord = new MainDashboardFrame(service, utilisateur);
            tableauDeBord.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Identifiant ou mot de passe incorrect.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}
