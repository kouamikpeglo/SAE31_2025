package fr.iutfbleau.sae31;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Écouteur de modifications pour la barre de recherche d'un {@link ListeRappelsPanel}.
 * <p>
 * Cette classe implémente {@link DocumentListener} et permet de réagir à chaque modification
 * du texte dans le champ de recherche afin de filtrer automatiquement la liste des rappels.
 * <p>
 * Contrairement aux classes anonymes, cette classe est externe et dédiée pour améliorer
 * la lisibilité et la maintenabilité du code.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 2.0
 * 
 */
public class RechercheDocumentListener implements DocumentListener {

    /** Référence au panel contenant la liste des rappels */
    private ListeRappelsPanel panel;

    /**
     * Crée un écouteur pour le panel spécifié.
     *
     * @param panel le {@link ListeRappelsPanel} qui doit être filtré lorsque le texte change
     */
    public RechercheDocumentListener(ListeRappelsPanel panel) {
        this.panel = panel; // Injection de dépendance
    }

    /**
     * Appelé lorsqu'une modification de style se produit.
     *
     * @param e l'événement de document
     */
    @Override
    public void changedUpdate(DocumentEvent e) {
        panel.filtrerRappels();
    }

    /**
     * Appelé lorsqu'une suppression de texte se produit.
     *
     * @param e l'événement de document
     */
    @Override
    public void removeUpdate(DocumentEvent e) {
        panel.filtrerRappels();
    }

    /**
     * Appelé lorsqu'une insertion de texte se produit.
     *
     * @param e l'événement de document
     */
    @Override
    public void insertUpdate(DocumentEvent e) {
        panel.filtrerRappels();
    }
}