package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

/**
 * Renderer personnalisé pour un {@link JComboBox} ou {@link JList} affichant les thèmes.
 * <p>
 * Cette classe implémente {@link ListCellRenderer} pour afficher à la fois :
 * <ul>
 *     <li>Le numéro du thème sous la forme "Thème X"</li>
 *     <li>La couleur correspondant au thème via {@link ThemePalette}</li>
 * </ul>
 * <p>
 * Lorsqu'un élément est sélectionné, une bordure noire est affichée autour du panneau.
 * Sinon, une bordure vide est appliquée pour un rendu homogène.
 * </p>
 * @author
 *   Tarehi Zaabay
 *   Kouami Kpeglo
 *   Arwa BenFraj
 * @version 1.0
 */
public class ThemeRenderer implements ListCellRenderer<Integer> {

    /** Panneau principal pour afficher le label avec la couleur de fond */
    private final JPanel panel = new JPanel(new BorderLayout());

    /** Label affichant le texte du thème */
    private final JLabel label = new JLabel();

    /**
     * Retourne le composant utilisé pour rendre un élément dans le {@link JComboBox} ou {@link JList}.
     *
     * @param list le JList ou JComboBox contenant les éléments
     * @param value l'entier représentant le thème
     * @param index l'index de l'élément dans la liste
     * @param isSelected true si l'élément est sélectionné
     * @param cellHasFocus true si l'élément a le focus
     * @return un composant graphique représentant l'élément
     */
    @Override
    public Component getListCellRendererComponent(JList<? extends Integer> list, Integer value, int index, boolean isSelected, boolean cellHasFocus) {

        if (value != null) {
            Color color = ThemePalette.getColorForTheme(value);
            panel.setBackground(color);
            label.setText("Thème " + value);
        }

        if (isSelected) {
            panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        } else {
            panel.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        }

        panel.removeAll();
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}