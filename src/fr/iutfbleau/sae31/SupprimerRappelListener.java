package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SupprimerRappelListener implements ActionListener {
    private ListeRappelsPanel panel;
    private PapillonFrame parent;

    public SupprimerRappelListener(ListeRappelsPanel panel, PapillonFrame parent) {
        this.panel = panel;
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (panel.hasSelectedRappel()) {
            Rappel selected = panel.getSelectedRappel();
            int confirmation = JOptionPane.showConfirmDialog(panel,
                "Voulez-vous vraiment supprimer ce rappel ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                parent.supprimerRappel(selected.getId());
            }
        } else {
            JOptionPane.showMessageDialog(panel,
                "Veuillez sélectionner un rappel à supprimer.",
                "Aucun rappel sélectionné",
                JOptionPane.WARNING_MESSAGE);
        }
    }
}
