package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

public class ColorComboBoxRenderer extends JLabel implements ListCellRenderer<Integer> {
    @Override
    public Component getListCellRendererComponent(JList<? extends Integer> list, Integer value,int index, boolean isSelected, boolean cellHasFocus) {
        setText("Thème " + (value + 1));

        Color themeColor = Rappel.getColorForTheme(value);
        setBackground(themeColor);
        setOpaque(true);

        if (isSelected) {
            setBackground(list.getSelectionBackground());
            setForeground(list.getSelectionForeground());
        } else {
            setForeground(list.getForeground());
        }

        return this;
    }
}
