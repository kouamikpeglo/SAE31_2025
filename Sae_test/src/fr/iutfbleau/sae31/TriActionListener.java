package fr.iutfbleau.sae31;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Écouteur pour les actions de tri dans le panneau de rappels.
 * <p>
 * Cette classe implémente {@link ActionListener} et permet de trier la liste
 * des rappels lorsqu'un critère de tri est sélectionné dans l'interface.
 * Elle est conçue comme une classe externe pour éviter les classes anonymes.
 * </p>
 * <p>
 * Lorsqu'une action est déclenchée (ex : sélection d'un critère dans un menu),
 * la méthode {@code trierRappels(String critere)} du panel associé est appelée.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class TriActionListener implements ActionListener {

    /** Panel parent contenant la liste des rappels */
    private ListeRappelsPanel panel;

    /**
     * Crée un écouteur pour le panneau de rappels.
     *
     * @param panel le panel contenant la liste des rappels à trier
     */
    public TriActionListener(ListeRappelsPanel panel) {
        this.panel = panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.trierRappels(panel.getCritereTri());
    }
}
