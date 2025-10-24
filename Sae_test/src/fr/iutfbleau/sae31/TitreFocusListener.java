package fr.iutfbleau.sae31;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class TitreFocusListener implements FocusListener {
    private NouveauRappelPanel panel;

    public TitreFocusListener(NouveauRappelPanel panel) {
        this.panel = panel;
    }

    @Override
    public void focusGained(FocusEvent e) {
        // Ne fait rien
    }

    @Override
    public void focusLost(FocusEvent e) {
        panel.validerChampTitre();
    }
}