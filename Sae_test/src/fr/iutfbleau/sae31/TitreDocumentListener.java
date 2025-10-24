package fr.iutfbleau.sae31;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Compte les modifications du champ titre pour activer ou désactiver
 * dynamiquement le bouton de validation dans NouveauRappelPanel.
 */
public class TitreDocumentListener implements DocumentListener {
    private NouveauRappelPanel panel;

    public TitreDocumentListener(NouveauRappelPanel panel) {
        this.panel = panel;
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        panel.validerFormulaire();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        panel.validerFormulaire();
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        panel.validerFormulaire();
    }
}