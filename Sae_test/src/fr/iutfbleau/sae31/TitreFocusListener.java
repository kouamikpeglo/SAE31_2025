package fr.iutfbleau.sae31;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

/**
 * Vérifie le champ titre lors de la perte de focus.
 * Compatible avec NouveauRappelPanel et DetailRappelPanel.
 */
public class TitreFocusListener implements FocusListener {

    private NouveauRappelPanel panelNouveau;
    private DetailRappelPanel panelDetail;

    // Constructeur pour NouveauRappelPanel
    public TitreFocusListener(NouveauRappelPanel panel) {
        this.panelNouveau = panel;
    }

    // Constructeur pour DetailRappelPanel
    public TitreFocusListener(DetailRappelPanel panel) {
        this.panelDetail = panel;
    }

    @Override
    public void focusGained(FocusEvent e) {
        // Rien à faire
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