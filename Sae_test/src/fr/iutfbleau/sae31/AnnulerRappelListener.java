package fr.iutfbleau.sae31;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Écouteur pour le bouton "Annuler" du panneau {@link DetailRappelPanel}.
 * <p>
 * Lorsqu'un utilisateur clique sur le bouton "Annuler", ce listener
 * fait revenir l'affichage vers la liste principale des rappels
 * en utilisant le {@link CardLayout}.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class AnnulerRappelListener implements ActionListener {

    /** Référence vers le panneau de détail du rappel. */
    private DetailRappelPanel panel;

    /**
     * Constructeur de l'écouteur.
     *
     * @param panel le panneau {@link DetailRappelPanel} associé
     */
    public AnnulerRappelListener(DetailRappelPanel panel) {
        this.panel = panel;
    }

    /**
     * Méthode exécutée lors du clic sur le bouton "Annuler".
     * <p>
     * Elle affiche la carte correspondant à la liste des rappels
     * dans le conteneur parent du panneau.
     * </p>
     *
     * @param e l'événement d'action déclenché par le clic
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        CardLayout cl = (CardLayout) panel.getParent().getLayout();
        cl.show(panel.getParent(), "LISTE_RAPPELS");
    }
}
