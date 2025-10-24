 package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Comparator;

public class ListeRappelsPanel extends JPanel {
    private PapillonFrame parent;
    private JList<Rappel> listeRappels;
    private DefaultListModel<Rappel> model;

    public ListeRappelsPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(5, 5, 5, 5)); // Marges réduites

        model = new DefaultListModel<>();
        listeRappels = new JList<>(model);
        listeRappels.setCellRenderer(new RappelCellRenderer());
        listeRappels.setBorder(new EmptyBorder(2, 2, 2, 2)); // Marges intérieures réduites
        listeRappels.setVisibleRowCount(5); // Moins de lignes visibles

        // Écouteur pour le double-clic
        listeRappels.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    Rappel selectedRappel = listeRappels.getSelectedValue();
                    if (selectedRappel != null) {
                        parent.afficherDetailRappel(selectedRappel);
                    }
                }
            }
        });

        // Bouton "Supprimer"
        JButton boutonSupprimer = new JButton("Supprimer");
        boutonSupprimer.addActionListener(e -> {
            Rappel selected = listeRappels.getSelectedValue();
            if (selected != null) {
                int confirmation = JOptionPane.showConfirmDialog(ListeRappelsPanel.this,
                    "Voulez-vous vraiment supprimer ce rappel ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION);
                if (confirmation == JOptionPane.YES_OPTION) {
                    parent.supprimerRappel(selected.getId());
                }
            } else {
                JOptionPane.showMessageDialog(ListeRappelsPanel.this,
                    "Veuillez sélectionner un rappel à supprimer.",
                    "Aucun rappel sélectionné",
                    JOptionPane.WARNING_MESSAGE);
            }
        });

        // Bouton "Modifier"
        JButton boutonModifier = new JButton("Modifier");
        boutonModifier.addActionListener(e -> {
            Rappel selected = listeRappels.getSelectedValue();
            if (selected != null) {
                parent.afficherDetailRappel(selected);
            }
        });

        // Bouton "Nouveau Rappel"
        JButton boutonNouveau = new JButton("Nouveau");
        boutonNouveau.addActionListener(e -> {
            parent.showPanel("NOUVEAU_RAPPEL", new NouveauRappelPanel(parent));
        });

        // Panel pour les boutons
        JPanel boutonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5)); // Espacement réduit
        boutonsPanel.add(boutonNouveau);
        boutonsPanel.add(boutonModifier);
        boutonsPanel.add(boutonSupprimer);

        add(new JScrollPane(listeRappels), BorderLayout.CENTER);
        add(boutonsPanel, BorderLayout.SOUTH);
    }

    public void mettreAJourListe(List<Rappel> rappels) {
        model.clear();
        rappels.sort(Comparator.comparingInt(Rappel::getRang));
        for (Rappel r : rappels) {
            model.addElement(r);
        }
    }
}
