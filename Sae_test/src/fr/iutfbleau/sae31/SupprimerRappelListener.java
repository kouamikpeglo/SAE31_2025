package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Écouteur pour le bouton de suppression d'un rappel.
 * <p>
 * Cette classe implémente {@link ActionListener} et gère la suppression d'un rappel
 * sélectionné dans un {@link ListeRappelsPanel}. Elle demande une confirmation à
 * l'utilisateur avant de supprimer le rappel via le {@link PapillonFrame} parent.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class SupprimerRappelListener implements ActionListener {

    /** Le panel contenant la liste des rappels */
    private ListeRappelsPanel panel;

    /** La fenêtre parent permettant d'effectuer la suppression */
    private PapillonFrame parent;

    /**
     * Crée un écouteur de suppression pour le panel et la fenêtre spécifiés.
     *
     * @param panel  le {@link ListeRappelsPanel} qui contient les rappels
     * @param parent le {@link PapillonFrame} permettant de supprimer le rappel
     */
    public SupprimerRappelListener(ListeRappelsPanel panel, PapillonFrame parent) {
        this.panel = panel;
        this.parent = parent;
    }

    /**
     * Appelé lorsque l'utilisateur clique sur le bouton de suppression.
     * <p>
     * Si un rappel est sélectionné, une boîte de dialogue demande la confirmation.
     * Si l'utilisateur confirme, le rappel est supprimé via le parent.
     * Sinon, une boîte de message informe qu'aucun rappel n'est sélectionné.
     * </p>
     *
     * @param e l'événement généré par le clic sur le bouton
     */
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
