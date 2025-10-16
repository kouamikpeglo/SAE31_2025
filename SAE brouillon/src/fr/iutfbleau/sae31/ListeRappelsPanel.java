package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Comparator; 

public class ListeRappelsPanel extends JPanel {
    private PapillonFrame parent;
    private JList<Rappel> listeRappels;
    private DefaultListModel<Rappel> model;

    public ListeRappelsPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());

        model = new DefaultListModel<>();
        listeRappels = new JList<>(model);
        listeRappels.setCellRenderer(new RappelCellRenderer());


        listeRappels.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Double-clic
                    Rappel selectedRappel = listeRappels.getSelectedValue();
                    if (selectedRappel != null) {
                        parent.afficherDetailRappel(selectedRappel);
                    }
                }
            }
        });

        JButton boutonSupprimer = new JButton("Supprimer");
        boutonSupprimer.addActionListener(e -> {
            Rappel selected = listeRappels.getSelectedValue();
            if (selected != null) {
                int confirmation = JOptionPane.showConfirmDialog(this,
                    "Voulez-vous vraiment supprimer ce rappel ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION);
                if (confirmation == JOptionPane.YES_OPTION) {
                    parent.supprimerRappel(selected.getId());
                }
            } else {
                JOptionPane.showMessageDialog(this,
                "Veuillez sélectionner un rappel à supprimer.",
                "Aucun rappel sélectionné",
                JOptionPane.WARNING_MESSAGE);
            }
        });

        JButton boutonModifier = new JButton("Modifier");
        boutonModifier.addActionListener(e -> {
            Rappel selected = listeRappels.getSelectedValue();
            if (selected != null) {
                parent.afficherDetailRappel(selected);
            }
        });

        JButton boutonNouveau = new JButton("Nouveau Rappel");
        boutonNouveau.addActionListener(e -> {
            parent.showListe(); 
            CardLayout cl = (CardLayout) getParent().getLayout();
            cl.show(getParent(), "NOUVEAU_RAPPEL");
        });

        JPanel boutonsPanel = new JPanel(new FlowLayout());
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
