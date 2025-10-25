package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

/**
 * Renderer pour le JComboBox des thèmes.
 * Affiche le nom et la couleur de chaque thème.
 */
public class ThemeRenderer implements ListCellRenderer<Integer> {

    private final JPanel panel = new JPanel(new BorderLayout());
    private final JLabel label = new JLabel();

    @Override
    public Component getListCellRendererComponent(JList<? extends Integer> list, Integer value, int index,
                                                  boolean isSelected, boolean cellHasFocus) {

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