package fr.iutfbleau.sae31;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

/**
 * Écouteur de perte de focus pour le champ titre d'un rappel.
 * <p>
 * Cette classe implémente {@link FocusListener} et permet de vérifier et valider
 * le contenu du champ titre lorsqu'il perd le focus. Elle est compatible avec
 * {@link NouveauRappelPanel} et {@link DetailRappelPanel}.
 * </p>
 * <p>
 * Lors de la perte de focus, la méthode {@code validerChampTitre()} du panel associé
 * est appelée pour effectuer les vérifications nécessaires.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class TitreFocusListener implements FocusListener {

    /** Panel associé pour la création d'un nouveau rappel */
    private NouveauRappelPanel panelNouveau;

    /** Panel associé pour la modification d'un rappel existant */
    private DetailRappelPanel panelDetail;

    /**
     * Crée un écouteur pour un {@link NouveauRappelPanel}.
     *
     * @param panel le panel de création de rappel
     */
    public TitreFocusListener(NouveauRappelPanel panel) {
        this.panelNouveau = panel;
    }

    /**
     * Crée un écouteur pour un {@link DetailRappelPanel}.
     *
     * @param panel le panel de modification de rappel
     */
    public TitreFocusListener(DetailRappelPanel panel) {
        this.panelDetail = panel;
    }

    @Override
    public void focusGained(FocusEvent e) {
        // Pas d'action à la prise de focus
    }

    @Override
    public void focusLost(FocusEvent e) {
        if (panelNouveau != null) {
            panelNouveau.validerChampTitre();
        } else if (panelDetail != null) {
            panelDetail.validerChampTitre();
        }
    }
}
