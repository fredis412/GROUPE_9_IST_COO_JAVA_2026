package com.ist.sallesport.ui;

import com.ist.sallesport.service.SalleSportService;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Thème par défaut utilisé.");
        }

        SalleSportService service = new SalleSportService();
        LoginFrame fenetreConnexion = new LoginFrame(service);
        fenetreConnexion.setVisible(true);
    }
}
