package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ListeRappelsPanel extends JPanel {
    private PapillonFrame parent;
    private DefaultListModel<Rappel> model;
    private JList<Rappel> listeRappels;

    public ListeRappelsPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        // Liste des rappels (exemple avec données fictives)
        model = new DefaultListModel<>();
        listeRappels = new JList<>(model);
        listeRappels.setCellRenderer(new RappelCellRenderer());
        listeRappels.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Rappel selected = listeRappels.getSelectedValue();
                if (selected != null) {
                    parent.showDetail(selected);
                }
            }
        });

        // Boutons
        JPanel boutons = new JPanel(new FlowLayout());
        JButton btnNouveau = new JButton("Nouveau");
        btnNouveau.addActionListener(e -> parent.showNouveau());

        boutons.add(btnNouveau);
        add(new JScrollPane(listeRappels), BorderLayout.CENTER);
        add(boutons, BorderLayout.SOUTH);

        // Chargement des données fictives
    }

    /*private void chargerDonneesFictives() {
        List<Rappel> rappels = new ArrayList<>();
        rappels.add(new Rappel("Réunion", "Réunion à 14h en salle A101", 0, 1));
        rappels.add(new Rappel("Devoir", "Rendre le projet SAE31", 1, 2));
        rappels.add(new Rappel("Courses", "Acheter du lait et du pain", 2, 3));

        for (Rappel r : rappels) {
            model.addElement(r);
        }
    }*/
}
