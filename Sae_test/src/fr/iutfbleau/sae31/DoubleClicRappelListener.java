package fr.iutfbleau.sae31;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * <b>DoubleClicRappelListener</b> — Écouteur de souris pour détecter
 * un double-clic sur un élément de la liste des rappels.
 * <p>
 * Lorsqu’un double-clic est effectué sur un rappel sélectionné dans
 * le panneau {@link ListeRappelsPanel}, la fenêtre principale
 * {@link PapillonFrame} affiche automatiquement le panneau de
 * lecture correspondant à ce rappel.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 2.0
 * 
 * @see ListeRappelsPanel
 * @see PapillonFrame
 * @see Rappel
 */
public class DoubleClicRappelListener extends MouseAdapter {

    /** Référence vers le panneau contenant la liste des rappels. */
    private ListeRappelsPanel panel;

    /** Référence vers la fenêtre principale pour la navigation. */
    private PapillonFrame parent;

    /**
     * Construit un écouteur de double-clic pour la liste des rappels.
     *
     * @param panel  le panneau {@link ListeRappelsPanel} surveillé
     * @param parent la fenêtre principale {@link PapillonFrame} permettant d’afficher la lecture du rappel
     */
    public DoubleClicRappelListener(ListeRappelsPanel panel, PapillonFrame parent) {
        this.panel = panel;
        this.parent = parent;
    }

    /**
     * Détecte un double-clic sur la liste des rappels.
     * <p>
     * Si un rappel est sélectionné, il est transmis à la méthode
     * {@link PapillonFrame#showLecture(Rappel)} pour l’afficher.
     * </p>
     *
     * @param e l’événement de souris déclenché lors du clic
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2 && panel.hasSelectedRappel()) {
            Rappel selectedRappel = panel.getSelectedRappel();
            parent.showLecture(selectedRappel);
        }
    }
}
