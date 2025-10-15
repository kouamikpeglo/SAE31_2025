package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

public class DetailRappelPanel extends JPanel {
    private PapillonFrame parent;
    private Rappel rappel;

    public DetailRappelPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
    }

    public void afficherRappel(Rappel rappel) {
        this.rappel = rappel;
        removeAll();

        // Affichage des détails
        JPanel details = new JPanel(new GridLayout(4, 1));
        details.add(new JLabel("Titre : " + rappel.getTitre()));
        details.add(new JLabel("Contenu : " + rappel.getContenu()));
        details.add(new JLabel("Thème : " + rappel.getTheme()));
        details.add(new JLabel("Rang : " + rappel.getRang()));

        // Bouton retour
        JButton btnRetour = new JButton("Retour");
        btnRetour.addActionListener(e -> parent.showListe());

        add(details, BorderLayout.CENTER);
        add(btnRetour, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }
}
