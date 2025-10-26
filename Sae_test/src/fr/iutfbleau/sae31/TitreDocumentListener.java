package fr.iutfbleau.sae31;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Écouteur de modifications pour le champ de texte du titre d'un rappel.
 * <p>
 * Cette classe implémente {@link DocumentListener} et permet de notifier automatiquement
 * le panel parent lorsqu'une modification est effectuée dans le champ titre.
 * Elle peut être utilisée soit avec {@link NouveauRappelPanel}, soit avec {@link DetailRappelPanel}.
 * </p>
 * <p>
 * Lorsqu'une modification est détectée (insertion, suppression ou changement de style),
 * la méthode {@code validerFormulaire()} du panel concerné est appelée.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class TitreDocumentListener implements DocumentListener {

    /** Panel associé pour la création d'un nouveau rappel */
    private NouveauRappelPanel panelNouveau;

    /** Panel associé pour la modification d'un rappel existant */
    private DetailRappelPanel panelDetail;

    /**
     * Crée un écouteur pour un {@link NouveauRappelPanel}.
     *
     * @param panel le panel de création de rappel
     */
    public TitreDocumentListener(NouveauRappelPanel panel) {
        this.panelNouveau = panel;
    }

    /**
     * Crée un écouteur pour un {@link DetailRappelPanel}.
     *
     * @param panel le panel de détail/modification de rappel
     */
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

    /**
     * Notifie le panel parent qu'une modification a eu lieu.
     * Appelle {@code validerFormulaire()} sur le panel associé.
     */
    private void notifierPanel() {
        if (panelNouveau != null) {
            panelNouveau.validerFormulaire();
        } else if (panelDetail != null) {
            panelDetail.validerFormulaire();
        }
    }
}