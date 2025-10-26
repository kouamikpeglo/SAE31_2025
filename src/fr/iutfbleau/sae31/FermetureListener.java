package fr.iutfbleau.sae31;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * <b>FermetureListener</b> — Écouteur de la fenêtre principale {@link PapillonFrame}.
 * <p>
 * Cette classe intercepte l’événement de fermeture de la fenêtre (clic sur la croix)
 * et déclenche la méthode {@link PapillonFrame#fermerApplication()} pour assurer
 * une fermeture propre de l’application (sauvegarde, nettoyage, etc.).
 * </p>
 * 
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 2.0
 * 
 * @see PapillonFrame
 */
public class FermetureListener extends WindowAdapter {

    /** Référence vers la fenêtre principale. */
    private PapillonFrame frame;

    /**
     * Constructeur de l’écouteur de fermeture.
     *
     * @param frame la fenêtre principale {@link PapillonFrame} à surveiller
     */
    public FermetureListener(PapillonFrame frame) {
        this.frame = frame;
    }

    /**
     * Méthode appelée lorsque l’utilisateur tente de fermer la fenêtre.
     * <p>
     * Appelle {@link PapillonFrame#fermerApplication()} pour effectuer
     * les opérations de fin nécessaires avant la fermeture complète.
     * </p>
     *
     * @param e l’événement de fermeture de la fenêtre
     */
    @Override
    public void windowClosing(WindowEvent e) {
        frame.fermerApplication();
    }
}