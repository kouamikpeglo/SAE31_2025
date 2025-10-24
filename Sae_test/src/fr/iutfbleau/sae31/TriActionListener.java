package fr.iutfbleau.sae31;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Écouteur pour le menu de tri.
 * Différence : Classe externe dédiée pour éviter les classes anonymes.
 */
public class TriActionListener implements ActionListener {
    private ListeRappelsPanel panel; // Référence au panel parent

    public TriActionListener(ListeRappelsPanel panel) {
        this.panel = panel; // Injection de dépendance
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.trierRappels(panel.getCritereTri()); // Appelle la méthode de tri
    }
}