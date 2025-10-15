package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

public class RappelCellRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value,
        int index, boolean isSelected, boolean cellHasFocus) {
        
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        
        if (value instanceof Rappel) {
            Rappel rappel = (Rappel) value;
            setText(rappel.getTitre());  // supposons que Rappel a une méthode getTitre()
        }
        
        return this;
    }
}
