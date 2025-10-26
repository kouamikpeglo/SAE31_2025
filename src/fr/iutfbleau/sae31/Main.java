package fr.iutfbleau.sae31;

/**
 * <b>Main</b> — Point d’entrée principal de l’application "Papillon".
 * <p>
 * Cette classe initialise et affiche la fenêtre principale {@link PapillonFrame},
 * qui contient l’ensemble de l’interface graphique de gestion des rappels.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 * @see PapillonFrame
 */
public class Main {

    /**
     * Méthode principale exécutée au démarrage de l’application.
     *
     * @param args arguments passés en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        PapillonFrame frame = new PapillonFrame();
        frame.setVisible(true);
    }
}
