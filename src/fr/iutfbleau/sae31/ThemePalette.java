package fr.iutfbleau.sae31;

import java.awt.Color;

/**
 * Classe utilitaire pour gérer les couleurs associées aux thèmes de rappels.
 * <p>
 * Cette classe fournit des méthodes statiques pour :
 * <ul>
 *     <li>Obtenir la couleur correspondant à un thème donné</li>
 *     <li>Connaître le nombre total de thèmes disponibles</li>
 * </ul>
 * <p>
 * Les thèmes sont représentés par des entiers allant de 0 à {@link #getNombreThemes()} - 1.
 * Si un thème invalide est fourni, la couleur retournée est {@link Color#WHITE}.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class ThemePalette {

    /** Tableau des couleurs associées à chaque thème */
    private static final Color[] THEME_COLORS = {
        new Color(255, 204, 204), // Thème 0 : Rose pâle
        new Color(204, 255, 204), // Thème 1 : Vert pâle
        new Color(204, 204, 255), // Thème 2 : Bleu pâle
        new Color(255, 255, 204), // Thème 3 : Jaune pâle
        new Color(255, 204, 255)  // Thème 4 : Violet pâle
    };

    /**
     * Retourne la couleur correspondant à un thème donné.
     *
     * @param theme un entier entre 0 et {@link #getNombreThemes()} - 1
     * @return la couleur associée au thème, ou {@link Color#WHITE} si le thème est invalide
     */
    public static Color getColorForTheme(int theme) {
        if (theme >= 0 && theme < THEME_COLORS.length) {
            return THEME_COLORS[theme];
        }
        return Color.WHITE;
    }

    /**
     * Retourne le nombre de thèmes disponibles.
     *
     * @return le nombre de thèmes définis dans {@link #THEME_COLORS}
     */
    public static int getNombreThemes() {
        return THEME_COLORS.length;
    }
}