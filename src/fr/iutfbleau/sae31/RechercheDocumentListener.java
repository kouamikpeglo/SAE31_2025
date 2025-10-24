/* @ version 2.0
@ author    Tarehi Zaabay
@           Kouami Kpeglo
@           Arwa BenFraj */

/** en cours de modification
package fr.iutfbleau.sae31;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

 * Écouteur pour la barre de recherche.
 * Différence : Classe externe dédiée pour éviter les classes anonymes.
 
public class RechercheDocumentListener implements DocumentListener {
    private ListeRappelsPanel panel; // Référence au panel parent

    public RechercheDocumentListener(ListeRappelsPanel panel) {
        this.panel = panel; // Injection de dépendance
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        panel.filtrerRappels(); // Appelle la méthode de filtrage
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        panel.filtrerRappels(); // Appelle la méthode de filtrage
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        panel.filtrerRappels(); // Appelle la méthode de filtrage
    }
}
*/