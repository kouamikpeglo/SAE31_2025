package fr.iutfbleau.sae31;

import java.awt.Color;

/**
 * Classe utilitaire pour gérer les couleurs associées aux thèmes de rappels.
 */
public class ThemePalette {

    private static final Color[] THEME_COLORS = {
        new Color(255, 204, 204), // Thème 0 : Rose pâle
        new Color(204, 255, 204), // Thème 1 : Vert pâle
        new Color(204, 204, 255), // Thème 2 : Bleu pâle
        new Color(255, 255, 204), // Thème 3 : Jaune pâle
        new Color(255, 204, 255)  // Thème 4 : Violet pâle
    };

    /**
     * Retourne la couleur correspondant à un thème donné.
     * @param theme un entier entre 0 et THEME_COLORS.length - 1
     * @return une couleur associée au thème, ou blanc par défaut
     */
    public static Color getColorForTheme(int theme) {
        if (theme >= 0 && theme < THEME_COLORS.length) {
            return THEME_COLORS[theme];
        }
        return Color.WHITE;
    }

    /**
     * Retourne le nombre de thèmes disponibles.
     * @return nombre de thèmes
     */
    public static int getNombreThemes() {
        return THEME_COLORS.length;
    }
}
