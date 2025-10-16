package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

public class RappelCellRenderer extends JLabel implements ListCellRenderer<Rappel> {
    @Override
    public Component getListCellRendererComponent(
        JList<? extends Rappel> list,
        Rappel value,
        int index,
        boolean isSelected,
        boolean cellHasFocus) {

        setText(value.getTitre());
        setOpaque(true);
        setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
        setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());

        // Couleurs par thème
        switch (value.getTheme()) {
            case 1: setBackground(Color.PINK); break;
            case 2: setBackground(Color.YELLOW); break;
            case 3: setBackground(Color.GREEN); break;
            case 4: setBackground(Color.CYAN); break;
            case 5: setBackground(Color.ORANGE); break;
        }

        return this;
    }
}
