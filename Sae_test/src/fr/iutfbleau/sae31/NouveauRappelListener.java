package fr.iutfbleau.sae31;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Écouteur pour le bouton "Nouveau Rappel".
 * <p>
 * Lorsqu’il est activé, cet écouteur demande à la fenêtre principale {@link PapillonFrame} 
 * d’afficher le panneau de création d’un nouveau rappel {@link NouveauRappelPanel}.
 * </p>
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 * @see PapillonFrame
 * @see NouveauRappelPanel
 */
public class NouveauRappelListener implements ActionListener {

    private PapillonFrame parent;

    /**
     * Constructeur.
     *
     * @param parent la fenêtre principale qui gère l’affichage des panneaux
     */
    public NouveauRappelListener(PapillonFrame parent) {
        this.parent = parent;
    }

    /**
     * Méthode appelée lorsque le bouton "Nouveau Rappel" est cliqué.
     * <p>
     * Affiche le panneau de création d’un nouveau rappel dans la fenêtre principale.
     * </p>
     *
     * @param e l’événement généré par le clic sur le bouton
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        parent.showPanel("NOUVEAU_RAPPEL", new NouveauRappelPanel(parent));
    }
}
