package fr.iutfbleau.sae31;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Écouteur pour le bouton "Modifier" d’un rappel.
 * <p>
 * Lorsque l’utilisateur clique sur le bouton, l’écouteur récupère le rappel sélectionné
 * dans {@link ListeRappelsPanel} et demande à la fenêtre principale {@link PapillonFrame}
 * d’afficher le panneau de détail permettant la modification de ce rappel.
 * </p>
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 * @see ListeRappelsPanel
 * @see PapillonFrame
 */
public class ModifierRappelListener implements ActionListener {

    private ListeRappelsPanel panel;
    private PapillonFrame parent;

    /**
     * Constructeur.
     *
     * @param panel le panneau de liste de rappels où l’utilisateur sélectionne un rappel
     * @param parent la fenêtre principale qui gère l’affichage des panneaux
     */
    public ModifierRappelListener(ListeRappelsPanel panel, PapillonFrame parent) {
        this.panel = panel;
        this.parent = parent;
    }

    /**
     * Méthode appelée lorsque le bouton "Modifier" est cliqué.
     * <p>
     * Si un rappel est sélectionné dans le panneau de liste, il affiche le panneau
     * de détail pour permettre sa modification.
     * </p>
     *
     * @param e l’événement généré par le clic sur le bouton
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Rappel selected = panel.getSelectedRappel();
        if (selected != null) {
            parent.afficherDetailRappel(selected);
        }
    }
}
