package fr.iut.fbleau.sae31.vue;

import javax.swing.*;
import java.awt.*;
import fr.iut.fbleau.sae31.controller.Controleur;

/**
 * Fenêtre principale de l’application Papillon.
 */
public class FenetrePrincipale extends JFrame {
    private Controleur controleur;
    private JCheckBox modeDaltonien;

    public FenetrePrincipale() {
        super("Papillon - Gestionnaire de rappels");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setAlwaysOnTop(true);
        this.setLayout(new BorderLayout());
        this.setSize(400, 300);

        JLabel titre = new JLabel("Les rappels", JLabel.CENTER);
        titre.setFont(new Font("SansSerif", Font.BOLD, 16));
        this.add(titre, BorderLayout.NORTH);

        JPanel centre = new JPanel();
        centre.setLayout(new BorderLayout());
        this.add(centre, BorderLayout.CENTER);

        JButton boutonAjouter = new JButton("Ajouter un rappel");
        this.add(boutonAjouter, BorderLayout.SOUTH);

        this.modeDaltonien = new JCheckBox("Mode achromatique (daltoniens)");
        this.modeDaltonien.addActionListener(e -> {
            fr.iut.fbleau.sae31.model.Theme.setModeAchromatique(modeDaltonien.isSelected());
            this.repaint();
        });
        this.add(modeDaltonien, BorderLayout.WEST);

        this.controleur = new Controleur(this);
        this.setVisible(true);
    }
}
