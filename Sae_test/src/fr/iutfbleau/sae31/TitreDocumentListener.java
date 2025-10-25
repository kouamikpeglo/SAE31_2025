package fr.iutfbleau.sae31;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Écouteur pour le champ titre.
 * Peut être utilisé dans NouveauRappelPanel ou DetailRappelPanel.
 */
public class TitreDocumentListener implements DocumentListener {

    private NouveauRappelPanel panelNouveau;
    private DetailRappelPanel panelDetail;

    // Constructeur pour NouveauRappelPanel
    public TitreDocumentListener(NouveauRappelPanel panel) {
        this.panelNouveau = panel;
    }

    // Constructeur pour DetailRappelPanel
    public TitreDocumentListener(DetailRappelPanel panel) {
        this.panelDetail = panel;
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        notifierPanel();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        notifierPanel();
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        notifierPanel();
    }

    private void notifierPanel() {
        if (panelNouveau != null) {
            panelNouveau.validerFormulaire();
        } else if (panelDetail != null) {
            panelDetail.validerFormulaire();
        }
    }
}